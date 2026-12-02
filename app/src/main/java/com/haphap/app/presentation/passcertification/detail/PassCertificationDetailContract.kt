package com.haphap.app.presentation.passcertification.detail

import androidx.compose.runtime.Immutable
import com.haphap.app.data.model.passcertification.PassCertificationDetailModel
import com.haphap.app.presentation.passcertification.model.PassCertificationImageModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

sealed interface PassCertificationDetailContract {
    companion object {
        private const val MAX_IMAGE_COUNT = 3
    }

    @Immutable
    data class State(
        val certification: PassCertificationDetailModel = PassCertificationDetailModel(),
        val isResubmitMode: Boolean = false,
        val newImages: ImmutableList<PassCertificationImageModel> = persistentListOf(),
        val detailUiState: PassCertificationDetailUiState = PassCertificationDetailUiState.Idle,
        val isSubmitting: Boolean = false,
        val maxImageCount: Int = MAX_IMAGE_COUNT,
    ) {
        val remainingImageCount: Int
            get() = maxImageCount - newImages.size

        val isResubmitEnabled: Boolean
            get() {
                val validImages = newImages.filter { !it.isError }
                return validImages.isNotEmpty() && validImages.all { it.imageId != null }
            }
    }

    sealed interface SideEffect {
        data object NavigateToComplete : SideEffect
        data class OnShowToast(
            val message: String,
            val isAlarm: Boolean = false,
        ) : SideEffect
    }
}

sealed interface PassCertificationDetailUiState {
    data object Idle : PassCertificationDetailUiState
    data object Loading : PassCertificationDetailUiState
    data object Success : PassCertificationDetailUiState
    data class Failure(
        val msg: String,
    ) : PassCertificationDetailUiState
}
