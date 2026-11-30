package com.haphap.app.presentation.calendar

import androidx.compose.runtime.Immutable
import com.haphap.app.data.model.calendar.CalendarPostingModel
import com.haphap.app.data.model.calendar.CalendarModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.PersistentMap
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import java.time.LocalDate
import java.time.YearMonth

sealed interface CalendarContract {
    @Immutable
    data class State(
        val selectedDate: LocalDate? = null,
        val calendarByMonth: PersistentMap<YearMonth, ImmutableList<CalendarModel>> = persistentMapOf(),
        val calendarCardList: ImmutableList<CalendarPostingModel> = persistentListOf(),
        val calendarUiState: CalendarUiState<List<CalendarModel>> = CalendarUiState.Idle,
        val calendarPostingsUiState: CalendarUiState<List<CalendarPostingModel>> = CalendarUiState.Idle,
    )

    sealed class SideEffect {
        data class NavigateToJobDetail(val postingId: Int) : SideEffect()
    }
}

sealed interface CalendarUiState<out T> {
    data object Idle : CalendarUiState<Nothing>
    data object Loading : CalendarUiState<Nothing>
    data class Success<T>(
        val data: T,
    ) : CalendarUiState<T>
    data class Failure(
        val msg: String,
    ) : CalendarUiState<Nothing>
}