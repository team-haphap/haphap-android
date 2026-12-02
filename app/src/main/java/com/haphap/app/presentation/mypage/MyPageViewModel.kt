package com.haphap.app.presentation.mypage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.haphap.app.data.repository.api.mypage.MyPageRepository
import com.haphap.app.data.repository.api.passcard.PassCardRepository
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
import kotlinx.coroutines.launch
import timber.log.Timber
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import javax.inject.Inject

@HiltViewModel
class MyPageViewModel @Inject constructor(
    private val myPageRepository: MyPageRepository,
    private val passCardRepository: PassCardRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MyPageContract.State())
    val uiState: StateFlow<MyPageContract.State> = _uiState.asStateFlow()

    private val _sideEffect = Channel<MyPageContract.SideEffect>()
    val sideEffect = _sideEffect.receiveAsFlow()

    private var passCardClickJob: Job? = null

    fun loadMyPage() {
        getMyPageSummary()
        getMyRegistrationsPreview()
    }

    private fun getMyPageSummary() {
        if (_uiState.value.myPageUiState !is MyPageUiState.Success) {
            _uiState.update { it.copy(myPageUiState = MyPageUiState.Loading) }
        }

        viewModelScope.launch {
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

    private fun getMyRegistrationsPreview() {
        if (_uiState.value.applicationListUiState !is MyPageUiState.Success) {
            _uiState.update { it.copy(applicationListUiState = MyPageUiState.Loading) }
        }

        viewModelScope.launch {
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

    fun onPassCardClick() {
        if (passCardClickJob?.isActive == true) return
        passCardClickJob = viewModelScope.launch {
            passCardRepository.getPassCardStorage()
                .onSuccess { passCards ->
                    val sevenDaysAgo = LocalDateTime.now().minus(RECENT_DAYS, ChronoUnit.DAYS)
                    val recentPassCard = passCards
                        .filter { it.approvedAt.isAfter(sevenDaysAgo) }
                        .maxByOrNull { it.approvedAt }
                    if (recentPassCard != null) {
                        _sideEffect.send(
                            MyPageContract.SideEffect.NavigateToPassCardDetail(
                                recentPassCard.id
                            )
                        )
                    } else {
                        _sideEffect.send(MyPageContract.SideEffect.NavigateToPassCardStorage)
                    }
                }
                .onFailure { error ->
                    Timber.e("$error 합격카드 보관함 조회에 실패했습니다")
                }
        }
    }

    fun onDisabledCertificationClick(type: PassCertificationType) = viewModelScope.launch {
        _sideEffect.send(OnShowToast(message = type.disabledToastMessage))
    }

    companion object {
        private const val RECENT_DAYS = 7L
    }
}
