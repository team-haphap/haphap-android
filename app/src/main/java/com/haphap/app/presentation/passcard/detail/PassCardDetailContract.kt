package com.haphap.app.presentation.passcard.detail

import androidx.compose.runtime.Immutable

sealed interface PassCardDetailContract {
    @Immutable
    data class State(
        val userName: String = "",
        val recruitName: String = "",
        val companyName: String = "",
        val logoUrl: String = "",
        val backgroundImageUrl: String = "",
        val stageName: String = "",
        val isBackgroundLoaded: Boolean = false,
        val isLogoLoaded: Boolean = false,
        val isInitialLoading: Boolean = true,
        val isCardLoading: Boolean = false,
    ) {
        val isSaveEnabled: Boolean
            get() = isBackgroundLoaded && isLogoLoaded && !isCardLoading
    }

    sealed class SideEffect {
        data class OnShowToast (
            val message: String,
            val isAlarm: Boolean = false,
        ): SideEffect()

        data object NavigateToHome : SideEffect()
    }
}
