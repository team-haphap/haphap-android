package com.haphap.app.presentation.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.haphap.app.data.model.myapplication.MyApplicationFilter
import com.haphap.app.data.repository.api.mypage.MyPageRepository
import com.haphap.app.presentation.myapplication.type.MyApplicationFilterType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MyApplicationViewModel @Inject constructor(
    private val myPageRepository: MyPageRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MyApplicationContract.State())
    val uiState = _uiState.asStateFlow()

    private var getMyApplicationsJob: Job? = null
    private var loadedFilter: MyApplicationFilter? = null

    init {
        getMyApplicationList(_uiState.value.queryFilter)
    }

    fun onFilterClick(filter: MyApplicationFilterType) {
        if (_uiState.value.selectedFilter == filter) return

        _uiState.update { it.copy(selectedFilter = filter) }
        val queryFilter = _uiState.value.queryFilter
        if (queryFilter == loadedFilter) {
            getMyApplicationsJob?.cancel()
            _uiState.update { it.copy(isRefreshing = false) }
        } else {
            getMyApplicationList(queryFilter)
        }
    }

    fun onRefresh() {
        if (_uiState.value.isRefreshing) return

        _uiState.update { it.copy(isRefreshing = true) }
        getMyApplicationList(_uiState.value.queryFilter)
    }

    private fun getMyApplicationList(filter: MyApplicationFilter) {
        getMyApplicationsJob?.cancel()
        getMyApplicationsJob = viewModelScope.launch {
            myPageRepository.getMyApplicationList(filter)
                .onSuccess { response ->
                    loadedFilter = filter
                    _uiState.update {
                        it.copy(
                            inProgressCount = response.inProgressCount,
                            closedCount = response.closedCount,
                            applicationList = response.applicationList,
                            isLoaded = true,
                        )
                    }
                }
                .onFailure { error ->
                    Timber.e("내 지원 내역 리스트를 불러오지 못했습니다. $error")
                }
            _uiState.update { it.copy(isRefreshing = false) }
        }
    }
}
