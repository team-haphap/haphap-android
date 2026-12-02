package com.haphap.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.haphap.app.data.repository.api.home.HomeRepository
import com.haphap.app.presentation.common.state.CategoryChipState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeContract.State())
    val uiState = _uiState.asStateFlow()

    private val _sideEffect = Channel<HomeContract.SideEffect>()
    val sideEffect = _sideEffect.receiveAsFlow()

    private var popularPostingsJob: Job? = null

    init {
        fetchAll()
    }

    fun onRefresh() {
        if (_uiState.value.isInitialLoading || _uiState.value.isRefreshing) return

        _uiState.update { it.copy(isRefreshing = true) }
        fetchAll()
    }

    private fun fetchAll() {
        viewModelScope.launch {
            joinAll(
                fetchBannerList(),
                fetchPopularPostings(),
                fetchMyApplications(),
                fetchRecentViews(),
            )
            while (popularPostingsJob?.isActive == true) {
                popularPostingsJob?.join()
            }
            _uiState.update { it.copy(isInitialLoading = false, isRefreshing = false) }
        }
    }

    private fun fetchBannerList(): Job =
        viewModelScope.launch {
            homeRepository.getBannerList()
                .onSuccess { banners ->
                    _uiState.update { it.copy(bannerList = banners.toImmutableList()) }
                }
                .onFailure { e ->
                    Timber.e(e, "배너 목록 조회 실패")
                }
            _uiState.update { it.copy(isBannerLoading = false) }
        }

    private fun fetchMyApplications(): Job =
        viewModelScope.launch {
            homeRepository.getMyApplications()
                .onSuccess { list ->
                    _uiState.update {
                        it.copy(myApplicationCardList = list.toImmutableList())
                    }
                }
                .onFailure { e ->
                    Timber.e(e, "내 지원 조회 실패")
                }
        }

    private fun fetchRecentViews(): Job =
        viewModelScope.launch {
            homeRepository.getRecentViews()
                .onSuccess { list ->
                    _uiState.update {
                        it.copy(recentJobCardList = list.toImmutableList())
                    }
                }
                .onFailure { e ->
                    Timber.e(e, "최근 조회한 공고 조회 실패")
                }
            _uiState.update { it.copy(isRecentJobLoading = false) }
        }

    private fun fetchPopularPostings(): Job {
        val categoryParam = _uiState.value.categoryChipState.queryCategoryList

        popularPostingsJob?.cancel()
        return viewModelScope.launch {
            homeRepository.getPopularPostings(categoryParam)
                .onSuccess { list ->
                    _uiState.update {
                        it.copy(
                            popularJobCardList = list.toImmutableList(),
                            isPopularJobError = false,
                        )
                    }
                }
                .onFailure { e ->
                    Timber.e(e, "인기 공고 조회 실패")
                    _uiState.update {
                        it.copy(
                            popularJobCardList = persistentListOf(),
                            isPopularJobError = true,
                        )
                    }
                }
            _uiState.update {
                it.copy(
                    isPopularJobLoading = false,
                    isPopularJobCardLoading = false,
                )
            }
        }.also { popularPostingsJob = it }
    }

    fun updateSelectedChips(category: String) {
        _uiState.update {
            it.copy(
                categoryChipState = it.categoryChipState.toggle(category),
                isPopularJobCardLoading = true,
            )
        }
        fetchPopularPostings()
    }

    fun showFilterBottomSheet() {
        _uiState.update { it.copy(isFilterBottomSheetVisible = true) }
    }

    fun dismissFilterBottomSheet() {
        _uiState.update { it.copy(isFilterBottomSheetVisible = false) }
    }

    fun applyFilter(chipState: CategoryChipState) {
        val currentState = _uiState.value
        val isChanged = !currentState.categoryChipState.hasSameSelection(chipState)
        val shouldFetch = isChanged || currentState.isPopularJobError

        _uiState.update {
            it.copy(
                categoryChipState = if (isChanged) chipState else it.categoryChipState,
                isFilterBottomSheetVisible = false,
                isPopularJobCardLoading = it.isPopularJobCardLoading || shouldFetch,
            )
        }
        if (shouldFetch) fetchPopularPostings()

        viewModelScope.launch {
            _sideEffect.send(HomeContract.SideEffect.ShowToast(chipState.appliedToastMessage))
        }
    }

    fun onProfileClick() = viewModelScope.launch {
        _sideEffect.send(HomeContract.SideEffect.NavigateToMyPage)
    }

    fun onSearchBarClick() = viewModelScope.launch {
        _sideEffect.send(HomeContract.SideEffect.NavigateToSearch)
    }

    fun onCardClick(postingId: Int) = viewModelScope.launch {
        _sideEffect.send(HomeContract.SideEffect.NavigateToJobDetail(postingId))
    }

    fun onBannerClick(linkUrl: String?) {
        val url = linkUrl ?: return
        viewModelScope.launch {
            _sideEffect.send(HomeContract.SideEffect.OpenUrl(url))
        }
    }

    fun refreshUserSections() {
        if (_uiState.value.isInitialLoading) return

        fetchMyApplications()
        fetchRecentViews()
    }
}
