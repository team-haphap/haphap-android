package com.haphap.app.presentation.mypage

import androidx.compose.runtime.Immutable
import com.haphap.app.data.model.mypage.MyRecentApplicationModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

sealed interface MyPageContract {
    @Immutable
    data class State(
        val profileUrl: String = "",
        val nickNameText: String = "",
        val point: Int = 0,
        val alarmCount: Int = 0,
        val rejectedCertificationCount: Int = 0,
        val approvedCertificationCount: Int = 0,
        val hasUpcomingAnnouncement: Boolean = false,
        val applicationList: ImmutableList<MyRecentApplicationModel> = persistentListOf(),
        val myPageUiState: MyPageUiState = MyPageUiState.Idle,
        val applicationListUiState: MyPageUiState = MyPageUiState.Idle,
    ) {
        val isLoading: Boolean
            get() = myPageUiState is MyPageUiState.Idle || myPageUiState is MyPageUiState.Loading

        val isApplicationLoading: Boolean
            get() = applicationListUiState is MyPageUiState.Idle ||
                applicationListUiState is MyPageUiState.Loading
    }

    sealed class SideEffect {
        data class OnShowToast(
            val message: String,
            val isAlarm: Boolean = false,
        ) : SideEffect()

        data class NavigateToPassCardDetail(val id: Int) : SideEffect()
        data object NavigateToPassCardStorage : SideEffect()
    }
}

sealed interface MyPageUiState {
    data object Idle : MyPageUiState
    data object Loading : MyPageUiState
    data object Success : MyPageUiState
    data class Failure(
        val msg: String,
    ) : MyPageUiState
}
