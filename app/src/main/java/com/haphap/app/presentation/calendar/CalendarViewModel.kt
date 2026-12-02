package com.haphap.app.presentation.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.haphap.app.core.extensions.toDateString
import com.haphap.app.data.repository.api.calendar.CalendarRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val calendarRepository: CalendarRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarContract.State())
    val uiState = _uiState.asStateFlow()

    private val _sideEffect = Channel<CalendarContract.SideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()

    private var currentYearMonth: YearMonth? = null
    private val calendarJobs = mutableMapOf<YearMonth, Job>()
    private var calendarPostingsJob: Job? = null

    init {
        updateSelectedDate(LocalDate.now())
    }

    fun updateSelectedDate(date: LocalDate) {
        _uiState.update { it.copy(selectedDate = date) }
        calendarPostings(date)
    }

    fun onCalendarCardClick(postingId: Int) {
        viewModelScope.launch {
            _sideEffect.send(CalendarContract.SideEffect.NavigateToJobDetail(postingId))
        }
    }

    fun calendar(yearMonth: YearMonth) {
        currentYearMonth = yearMonth

        _uiState.update { state ->
            val cached = state.calendarByMonth[yearMonth]
            state.copy(
                calendarUiState = if (cached != null) {
                    CalendarUiState.Success(cached)
                } else {
                    CalendarUiState.Loading
                },
            )
        }

        // 현재 월은 캐시가 있어도 최신 데이터로 갱신하고, 앞뒤 월은 캐시가 없을 때만 미리 불러온다
        fetchCalendar(yearMonth, forceRefresh = true)
        fetchCalendar(yearMonth.minusMonths(1))
        fetchCalendar(yearMonth.plusMonths(1))
    }

    private fun fetchCalendar(yearMonth: YearMonth, forceRefresh: Boolean = false) {
        if (calendarJobs[yearMonth]?.isActive == true) return
        if (!forceRefresh && yearMonth in _uiState.value.calendarByMonth) return

        calendarJobs[yearMonth] = viewModelScope.launch {
            calendarRepository.getCalendar(date = yearMonth.toDateString())
                .onSuccess { models ->
                    _uiState.update { state ->
                        state.copy(
                            calendarByMonth = state.calendarByMonth.put(yearMonth, models.toPersistentList()),
                            calendarUiState = if (yearMonth == currentYearMonth) {
                                CalendarUiState.Success(models)
                            } else {
                                state.calendarUiState
                            },
                        )
                    }
                }
                .onFailure { throwable ->
                    Timber.e(throwable)
                    _uiState.update { state ->
                        if (yearMonth == currentYearMonth && yearMonth !in state.calendarByMonth) {
                            state.copy(calendarUiState = CalendarUiState.Failure(throwable.message ?: "오류"))
                        } else {
                            state
                        }
                    }
                }
        }
    }

    private fun calendarPostings(date: LocalDate) {
        _uiState.update { it.copy(calendarPostingsUiState = CalendarUiState.Loading) }

        calendarPostingsJob?.cancel()
        calendarPostingsJob = viewModelScope.launch {
            calendarRepository.getCalendarPostings(date = date.toDateString())
                .onSuccess { models ->
                    _uiState.update {
                        it.copy(
                            calendarPostingsUiState = CalendarUiState.Success(models),
                            calendarCardList = models.toPersistentList(),
                        )
                    }
                }
                .onFailure { throwable ->
                    Timber.e(throwable)
                    _uiState.update {
                        it.copy(calendarPostingsUiState = CalendarUiState.Failure(throwable.message ?: "오류"))
                    }
                }
        }
    }
}
