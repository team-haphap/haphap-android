package com.haphap.app.presentation.jobdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.haphap.app.core.designsystem.component.button.HapHapBasicButton
import com.haphap.app.core.designsystem.component.circular_progress_indicator.HapHapPullToRefreshBox
import com.haphap.app.core.designsystem.component.empty.HapHapIconEmpty
import com.haphap.app.core.designsystem.component.error.HapHapErrorView
import com.haphap.app.core.designsystem.component.image.UrlImage
import com.haphap.app.core.designsystem.component.toast.LocalToastTrigger
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.ButtonSize
import com.haphap.app.core.designsystem.type.ButtonType
import com.haphap.app.core.extensions.toastBottomInset
import com.haphap.app.data.model.detail.JobParticipantModel
import com.haphap.app.data.model.detail.JobResultModel
import com.haphap.app.data.model.detail.JobResultTabModel
import com.haphap.app.data.model.detail.JobStepModel
import com.haphap.app.data.model.detail.JobTitleModel
import com.haphap.app.presentation.jobdetail.JobDetailContract.SideEffect.NavigateToRegister
import com.haphap.app.presentation.jobdetail.JobDetailContract.SideEffect.OnShowToast
import com.haphap.app.presentation.jobdetail.component.JobDetailTitleSection
import com.haphap.app.presentation.jobdetail.component.JobDetailTopBar
import com.haphap.app.presentation.jobdetail.component.JobParticipantSection
import com.haphap.app.presentation.jobdetail.component.JobResultCard
import com.haphap.app.presentation.jobdetail.component.JobResultTabRow
import com.haphap.app.presentation.jobdetail.component.JobStageStepRow
import com.haphap.app.presentation.jobdetail.component.JobStepReportItem
import com.haphap.app.presentation.jobdetail.type.JobResultCardType
import com.haphap.app.presentation.jobdetail.type.JobStepStatus
import kotlinx.collections.immutable.persistentListOf

@Composable
fun JobDetailRoute(
    navigateBack: () -> Unit,
    navigateToRegister: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: JobDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    val showToast = LocalToastTrigger.current

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.sideEffect.collect { sideEffect ->
                when (sideEffect) {
                    is OnShowToast -> {
                        showToast.invoke(sideEffect.message, sideEffect.isAlarm)
                    }

                    is NavigateToRegister -> {
                        navigateToRegister(sideEffect.postingId)
                    }
                }
            }
        }
    }

    if (uiState.isError) {
        HapHapErrorView(
            onBackClick = navigateBack,
            modifier = modifier,
        )
    } else {
        JobDetailScreen(
            uiState = uiState,
            onBackClick = navigateBack,
            onScrapClick = viewModel::onScrapClick,
            onAlarmClick = viewModel::onAlarmClick,
            onTabClick = viewModel::updateSelectedTab,
            onRefresh = viewModel::onRefresh,
            onRegisterClick = viewModel::onRegisterClick,
            modifier = modifier,
        )
    }
}

@Composable
private fun JobDetailScreen(
    uiState: JobDetailContract.State,
    onBackClick: () -> Unit,
    onScrapClick: () -> Unit,
    onAlarmClick: () -> Unit,
    onTabClick: (Int) -> Unit,
    onRefresh: () -> Unit,
    onRegisterClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            JobDetailTopBar(
                onBackClick = onBackClick,
                onScrapClick = onScrapClick,
                onAlarmClick = onAlarmClick,
                isScrapActive = uiState.isScrapActive,
                isAlarmActive = uiState.isAlarmActive,
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(HapHapTheme.colors.white)
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .toastBottomInset(),
            ) {
                HapHapBasicButton(
                    text = "등록하기",
                    size = ButtonSize.Large,
                    colorType = ButtonType.Primary(enabled = true),
                    onClick = onRegisterClick,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(HapHapTheme.colors.white)
                .padding(innerPadding),
        ) {
            HapHapPullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier.fillMaxSize(),
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    item { Spacer(modifier = Modifier.height(12.dp)) }

                    item {
                        JobDetailTitleSection(
                            companyName = uiState.titleInfo.companyName,
                            jobTitle = uiState.titleInfo.postingTitle,
                            keywords = uiState.titleInfo.keywords,
                            statusText = uiState.titleInfo.currentState,
                        )
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }

                    item {
                        UrlImage(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(360f / 190f),
                            url = uiState.bannerImageUrl,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                        )
                    }

                    item { Spacer(modifier = Modifier.height(24.dp)) }

                    item {
                        SectionTitle(title = "전형 단계")
                        Spacer(modifier = Modifier.height(9.dp))
                        JobStageStepRow(steps = uiState.stages)
                        Spacer(modifier = Modifier.height(24.dp))

                    }

                    item {
                        SectionTitle(title = "전형별 등록 결과")
                        Spacer(modifier = Modifier.height(13.dp))

                        JobResultTabRow(
                            stages = uiState.resultTabs,
                            selectedStage = uiState.selectedTab,
                            onStageClick = onTabClick,
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.padding(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            JobResultCard(
                                type = JobResultCardType.PASS,
                                count = uiState.result.passCount,
                                modifier = Modifier.weight(1f),
                            )
                            JobResultCard(
                                type = JobResultCardType.FAIL,
                                count = uiState.result.failCount,
                                modifier = Modifier.weight(1f),
                            )
                            JobResultCard(
                                type = JobResultCardType.PENDING,
                                count = uiState.result.pendingCount,
                                modifier = Modifier.weight(1f),
                            )
                        }

                        Spacer(modifier = Modifier.height(36.dp))

                    }

                    item {
                        JobParticipantSection(
                            registeredCount = uiState.participant.registeredCount,
                            profileImages = uiState.participant.profileImages,
                            additionalCount = uiState.participant.additionalParticipantCount,
                        )
                    }

                    item { Spacer(modifier = Modifier.height(24.dp)) }

                    item {
                        HorizontalDivider(
                            thickness = 2.dp,
                            color = HapHapTheme.colors.gray100,
                        )
                    }

                    item { Spacer(modifier = Modifier.height(24.dp)) }

                    item {
                        SectionTitle(title = "실시간 전형 제보")
                    }

                    item { Spacer(modifier = Modifier.height(9.dp)) }

                    if (uiState.reports.isEmpty()) {
                        item {
                            Spacer(modifier = Modifier.height(8.dp))

                            HapHapIconEmpty(
                                text = "오늘은 아직 공유된 결과가 없어요",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(color = HapHapTheme.colors.white),
                            )
                        }
                    } else {
                        items(
                            items = uiState.reports.take(15),
                            key = { it.id },
                        ) { report ->
                            JobStepReportItem(
                                time = report.time,
                                nickName = report.nickName,
                                result = report.result,
                                stage = report.stage,
                            )
                        }
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(
    title: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = title,
        style = HapHapTheme.typography.body.b18,
        color = HapHapTheme.colors.gray800,
        modifier = modifier.padding(horizontal = 20.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun JobDetailScreenPreview() {
    HapHapTheme {
        var selectedTab by remember { mutableStateOf(0) }

        JobDetailScreen(
            uiState = JobDetailContract.State(
                titleInfo = JobTitleModel(
                    companyName = "카카오 에너지",
                    postingTitle = "태양광 사업 정책기획 태양광 사업 정책기획 태양광 사업 정책기획 태양광 사업 정책기획 태양광 사업 정책기획",
                    keywords = persistentListOf("사업/기획", "양재 본사", "UXUI"),
                    currentState = "1차 면접 진행 중",
                ),
                stages = persistentListOf(
                    JobStepModel(1, 1, "서류", JobStepStatus.COMPLETED),
                    JobStepModel(2, 2, "서류", JobStepStatus.COMPLETED),
                    JobStepModel(3, 3, "1차면접", JobStepStatus.IN_PROGRESS),
                    JobStepModel(4, 4, "레퍼런스체크 (최종)", JobStepStatus.IN_PROGRESS),
                    JobStepModel(5, 5, "레퍼런스체크 (최종)", JobStepStatus.IN_PROGRESS),
                    JobStepModel(6, 6, "레퍼런스체크 (최종)", JobStepStatus.IN_PROGRESS),
                ),
                resultTabs = persistentListOf(
                    JobResultTabModel(1, "서류"),
                    JobResultTabModel(2, "인적성"),
                    JobResultTabModel(3, "코딩테스트"),
                    JobResultTabModel(4, "1차면접"),
                    JobResultTabModel(5, "2차면접"),
                ),
                selectedTab = selectedTab,
                result = JobResultModel(
                    passCount = 12,
                    failCount = 12,
                    pendingCount = 12,
                ),
                participant = JobParticipantModel(
                    registeredCount = 132,
                    profileImages = persistentListOf("", "", "", ""),
                    additionalParticipantCount = 129,
                ),
                reports = persistentListOf(),
            ),
            onBackClick = {},
            onScrapClick = {},
            onAlarmClick = {},
            onTabClick = { selectedTab = it },
            onRefresh = {},
            onRegisterClick = {},
        )
    }
}
