package com.haphap.app.presentation.jobdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.haphap.app.data.repository.api.detail.JobDetailRepository
import com.haphap.app.data.repository.api.scrap.ScrapRepository
import com.haphap.app.data.repository.api.viewcount.ViewCountRepository
import com.haphap.app.presentation.jobdetail.JobDetailContract.SideEffect.NavigateToRegister
import com.haphap.app.presentation.jobdetail.JobDetailContract.SideEffect.OnShowToast
import com.haphap.app.presentation.jobdetail.navigation.JobDetail
import dagger.hilt.android.lifecycle.HiltViewModel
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
class JobDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val jobDetailRepository: JobDetailRepository,
    private val viewCountRepository: ViewCountRepository,
    private val scrapRepository: ScrapRepository,
) : ViewModel() {

    private val postingId: Int = savedStateHandle.toRoute<JobDetail>().postingId

    private val _uiState = MutableStateFlow(JobDetailContract.State())
    val uiState = _uiState.asStateFlow()

    private val _sideEffect = Channel<JobDetailContract.SideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()

    private var isScrapStateLoaded = false
    private var scrapJob: Job? = null

    init {
        fetchAll()
        recordView()
        viewCount()
    }

    private fun viewCount() {
        viewModelScope.launch {
            viewCountRepository.patchViewCount(postingId)
                .onSuccess { model ->
                    Timber.e("$model 공고 조회 기록 성공했습니다.")
                }
                .onFailure { throwable ->
                    Timber.e("$throwable 공고 조회 기록 실패했습니다.")
                }
        }
    }

    private fun recordView() {
        viewModelScope.launch {
            viewCountRepository.patchRecordView(postingId)
                .onSuccess { model ->
                    Timber.e("$model 공고 조회 기록 성공했습니다.")
                }
                .onFailure { throwable ->
                    Timber.e("$throwable 공고 조회 기록 실패했습니다.")
                }
        }
    }

    fun onRegisterClick() {
        viewModelScope.launch {
            _sideEffect.send(NavigateToRegister(postingId))
        }
    }

    fun onRefreshClick() {
        viewModelScope.launch {
            jobDetailRepository.getJobPostingDetail(postingId)
                .onSuccess { model ->
                    Timber.d("실시간 전형 제보 새로고침 성공했습니다.")
                    _uiState.update { currentState ->
                        currentState.copy(reports = model.reports)
                    }
                }
                .onFailure { throwable ->
                    Timber.e("$throwable 실시간 전형 제보 조회 실패했습니다.")
                }
        }
    }

    fun onRefresh() {
        if (_uiState.value.isRefreshing) return

        _uiState.update { it.copy(isRefreshing = true) }
        fetchAll()
    }

    private fun fetchAll() {
        viewModelScope.launch {
            joinAll(
                fetchJobPostingDetail(),
                fetchJobPostingStages(),
                fetchJobPostingStageStatuses(),
            )
            _uiState.update { it.copy(isRefreshing = false) }
        }
    }

    fun updateSelectedTab(index: Int) {
        _uiState.update { currentState ->
            currentState.copy(selectedTab = index)
        }
        _uiState.value.resultTabs.getOrNull(index)?.let { tab ->
            fetchJobPostingStageStatistic(tab.stageId)
        }
    }

    private fun fetchJobPostingDetail(): Job {
        _uiState.update { it.copy(uiState = JobDetailUiState.Loading) }

        return viewModelScope.launch {
            jobDetailRepository.getJobPostingDetail(postingId)
                .onSuccess { model ->
                    _uiState.update { currentState ->
                        currentState.copy(
                            titleInfo = model.titleInfo,
                            bannerImageUrl = model.bannerImageUrl,
                            participant = model.participant,
                            reports = model.reports,
                            isAlarmActive = model.alarmEnabled,
                            isScrapActive = if (scrapJob?.isActive == true) {
                                currentState.isScrapActive
                            } else {
                                model.isScrapped
                            },
                            uiState = JobDetailUiState.Success,
                        )
                    }
                    isScrapStateLoaded = true
                }
                .onFailure { throwable ->
                    Timber.e("$throwable 공고 상세 조회 실패했습니다.")
                    _uiState.update { currentState ->
                        currentState.copy(
                            uiState = JobDetailUiState.Failure(
                                msg = throwable.message ?: "공고 상세 조회 중 오류가 발생했습니다.",
                            ),
                        )
                    }
                }
        }
    }

    private fun fetchJobPostingStages(): Job {
        return viewModelScope.launch {
            jobDetailRepository.getJobPostingStages(postingId)
                .onSuccess { resultTabs ->
                    _uiState.update { currentState ->
                        currentState.copy(resultTabs = resultTabs.toImmutableList())
                    }
                    resultTabs.getOrNull(_uiState.value.selectedTab)?.let { tab ->
                        fetchJobPostingStageStatistic(tab.stageId).join()
                    }
                }
                .onFailure { throwable ->
                    Timber.e("$throwable 전형 단계 조회 실패했습니다.")
                    _uiState.update { currentState ->
                        currentState.copy(
                            uiState = JobDetailUiState.Failure(
                                msg = throwable.message ?: "전형 단계 조회 중 오류가 발생했습니다.",
                            ),
                        )
                    }
                }
        }
    }

    private fun fetchJobPostingStageStatistic(stageId: Int): Job {
        return viewModelScope.launch {
            jobDetailRepository.getJobPostingStageStatistic(postingId, stageId)
                .onSuccess { result ->
                    _uiState.update { currentState ->
                        currentState.copy(result = result)
                    }
                }
                .onFailure { throwable ->
                    Timber.e("$throwable 전형별 집계 조회 실패했습니다.")
                    _uiState.update { currentState ->
                        currentState.copy(
                            uiState = JobDetailUiState.Failure(
                                msg = throwable.message ?: "전형별 집계 조회 중 오류가 발생했습니다.",
                            ),
                        )
                    }
                }
        }
    }

    private fun fetchJobPostingStageStatuses(): Job {
        return viewModelScope.launch {
            jobDetailRepository.getJobPostingStageStatuses(postingId)
                .onSuccess { stages ->
                    _uiState.update { currentState ->
                        currentState.copy(stages = stages.toImmutableList())
                    }
                }
                .onFailure { throwable ->
                    Timber.e("$throwable 전형 단계 진행 상태 조회 실패했습니다.")
                    _uiState.update { currentState ->
                        currentState.copy(
                            uiState = JobDetailUiState.Failure(
                                msg = throwable.message ?: "전형 단계 진행 상태 조회 중 오류가 발생했습니다.",
                            ),
                        )
                    }
                }
        }
    }

    fun onAlarmClick() {
        viewModelScope.launch {
            val isAlarmActive = _uiState.value.isAlarmActive

            if (isAlarmActive) {
                jobDetailRepository.deleteJobPostingAlarm(postingId)
                    .onSuccess {
                        _uiState.update { currentState ->
                            currentState.copy(isAlarmActive = false)
                        }
                        _sideEffect.send(OnShowToast(message = "알림 설정이 해제되었어요!"))
                    }
                    .onFailure { throwable ->
                        Timber.e("$throwable 알람 해제 실패했습니다.")
                    }
            } else {
                jobDetailRepository.setJobPostingAlarm(postingId)
                    .onSuccess {
                        _uiState.update { currentState ->
                            currentState.copy(isAlarmActive = true)
                        }
                        _sideEffect.send(OnShowToast(message = "알림 설정이 완료되었어요!"))
                    }
                    .onFailure { throwable ->
                        Timber.e("$throwable 알람 설정 실패했습니다.")
                    }
            }
        }
    }

    fun onScrapClick() {
        if (!isScrapStateLoaded || scrapJob?.isActive == true) return

        scrapJob = viewModelScope.launch {
            val isScrapActive = _uiState.value.isScrapActive

            if (isScrapActive) {
                scrapRepository.deleteScrap(postingId)
                    .onSuccess { isScrapped ->
                        _uiState.update { currentState ->
                            currentState.copy(isScrapActive = isScrapped)
                        }
                        _sideEffect.send(OnShowToast(message = "찜한 공고에서 취소했어요.", isAlarm = false))
                    }
                    .onFailure { throwable ->
                        Timber.e("$throwable 찜 취소 실패했습니다.")
                    }
            } else {
                scrapRepository.postScrap(postingId)
                    .onSuccess { isScrapped ->
                        _uiState.update { currentState ->
                            currentState.copy(isScrapActive = isScrapped)
                        }
                        _sideEffect.send(OnShowToast(message = "찜한 공고에 추가했어요.", isAlarm = false))
                    }
                    .onFailure { throwable ->
                        Timber.e("$throwable 찜하기 실패했습니다.")
                    }
            }
        }
    }
}
