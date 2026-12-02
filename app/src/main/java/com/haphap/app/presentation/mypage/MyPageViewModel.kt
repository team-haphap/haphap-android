package com.haphap.app.presentation.mypage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.haphap.app.data.repository.api.mypage.MyPageRepository
import com.haphap.app.presentation.mypage.MyPageContract.SideEffect.OnShowToast
import com.haphap.app.presentation.mypage.type.PassCertificationType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MyPageViewModel @Inject constructor(
    private val myPageRepository: MyPageRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MyPageContract.State())
    val uiState: StateFlow<MyPageContract.State> = _uiState.asStateFlow()

    private val _sideEffect = Channel<MyPageContract.SideEffect>()
    val sideEffect = _sideEffect.receiveAsFlow()

    private var loadJob: Job? = null

    fun loadMyPage() {
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            joinAll(
                getMyPageSummary(),
                getMyRegistrationsPreview(),
            )
            _uiState.update { it.copy(isRefreshing = false) }
        }
    }

    fun onRefresh() {
        if (loadJob?.isActive == true) return

        _uiState.update { it.copy(isRefreshing = true) }
        loadMyPage()
    }

    private fun getMyPageSummary(): Job {
        if (_uiState.value.myPageUiState !is MyPageUiState.Success) {
            _uiState.update { it.copy(myPageUiState = MyPageUiState.Loading) }
        }

        return viewModelScope.launch {
            myPageRepository.getMyPageSummary()
                .onSuccess { model ->
                    _uiState.update {
                        it.copy(
                            myPageUiState = MyPageUiState.Success,
                            profileUrl = model.profileImageUrl,
                            nickNameText = model.nickname,
                            point = model.point,
                            rejectedCertificationCount = model.rejectedCertificationCount,
                            approvedCertificationCount = model.approvedCertificationCount,
                            hasUpcomingAnnouncement = model.hasUpcomingAnnouncement,
                        )
                    }
                }
                .onFailure { throwable ->
                    Timber.e(throwable)
                    _uiState.update {
                        it.copy(
                            myPageUiState = MyPageUiState.Failure(
                                throwable.message ?: "오류"
                            )
                        )
                    }
                }
        }
    }

    private fun getMyRegistrationsPreview(): Job {
        if (_uiState.value.applicationListUiState !is MyPageUiState.Success) {
            _uiState.update { it.copy(applicationListUiState = MyPageUiState.Loading) }
        }

        return viewModelScope.launch {
            myPageRepository.getMyRegistrationsPreview()
                .onSuccess { models ->
                    _uiState.update {
                        it.copy(
                            applicationList = models.toPersistentList(),
                            applicationListUiState = MyPageUiState.Success,
                        )
                    }
                }
                .onFailure { error ->
                    Timber.e(error)
                    _uiState.update {
                        it.copy(
                            applicationListUiState = MyPageUiState.Failure(
                                error.message ?: "오류"
                            )
                        )
                    }
                }
        }
    }

    fun onDisabledCertificationClick(type: PassCertificationType) = viewModelScope.launch {
        _sideEffect.send(OnShowToast(message = type.disabledToastMessage))
    }
}
