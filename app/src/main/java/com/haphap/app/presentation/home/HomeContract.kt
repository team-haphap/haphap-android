package com.haphap.app.presentation.home

import androidx.compose.runtime.Immutable
import com.haphap.app.data.model.home.BannerItemModel
import com.haphap.app.data.model.home.MyApplicationCardModel
import com.haphap.app.data.model.home.PopularJobCardModel
import com.haphap.app.data.model.home.RecentJobCardModel
import com.haphap.app.presentation.common.state.CategoryChipState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

sealed interface HomeContract {
    @Immutable
    data class State(
        val bannerList: ImmutableList<BannerItemModel> = persistentListOf(),
        val categoryChipState: CategoryChipState = CategoryChipState(),
        val myApplicationCardList: ImmutableList<MyApplicationCardModel> = persistentListOf(),
        val recentJobCardList: ImmutableList<RecentJobCardModel> = persistentListOf(),
        val popularJobCardList: ImmutableList<PopularJobCardModel> = persistentListOf(),
        val isPopularJobError: Boolean = false,
        val isFilterBottomSheetVisible: Boolean = false,
        val isInitialLoading: Boolean = true,
        val isBannerLoading: Boolean = true,
        val isRecentJobLoading: Boolean = true,
        val isPopularJobLoading: Boolean = true,
        val isPopularJobCardLoading: Boolean = false,
        val isRefreshing: Boolean = false,
    )

    sealed interface SideEffect {
        data object NavigateToSearch : SideEffect
        data object NavigateToJobList : SideEffect
        data class NavigateToJobDetail(val postingId: Int) : SideEffect
        data object NavigateToMyPage : SideEffect
        data class OpenUrl(val url: String) : SideEffect
        data class ShowToast(val message: String) : SideEffect
    }
}
