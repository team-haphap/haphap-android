package com.haphap.app.presentation.leave

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.haphap.app.core.designsystem.component.button.HapHapBasicButton
import com.haphap.app.core.designsystem.component.toast.LocalToastTrigger
import com.haphap.app.core.designsystem.component.topbar.HapHapTopBar
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.ButtonSize
import com.haphap.app.core.designsystem.type.ButtonType
import com.haphap.app.core.extensions.toastBottomInset
import com.haphap.app.presentation.leave.LeaveContract.SideEffect.NavigateToLeaveComplete
import com.haphap.app.presentation.leave.LeaveContract.SideEffect.NavigateToSetting
import com.haphap.app.presentation.leave.LeaveContract.SideEffect.OnShowToast
import com.haphap.app.presentation.leave.component.LeaveCheckItem
import com.haphap.app.presentation.leave.component.LeaveNoticeCard
import com.haphap.app.presentation.leave.type.LeaveReasonType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive

@Composable
fun LeaveRoute(
    navigateBack: () -> Unit,
    navigateToLeaveComplete: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LeaveViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    val showToast = LocalToastTrigger.current

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.sideEffect.collect { sideEffect ->
                when (sideEffect) {
                    is NavigateToSetting -> navigateBack()
                    is NavigateToLeaveComplete -> navigateToLeaveComplete()
                    is OnShowToast -> showToast(sideEffect.message, sideEffect.isAlarm)
                }
            }
        }
    }

    LeaveScreen(
        uiState = uiState,
        etcReasonState = viewModel.etcReasonState,
        onBackClick = viewModel::onBackClick,
        onReasonClick = viewModel::onReasonClick,
        onLeaveClick = viewModel::onLeaveClick,
        modifier = modifier,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LeaveScreen(
    uiState: LeaveContract.State,
    etcReasonState: TextFieldState,
    onBackClick: () -> Unit,
    onReasonClick: (LeaveReasonType) -> Unit,
    onLeaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()
    val isImeVisible = WindowInsets.isImeVisible
    val isEtcSelected = uiState.selectedReason == LeaveReasonType.ETC

    LaunchedEffect(isImeVisible, isEtcSelected) {
        if (isImeVisible || isEtcSelected) {
            snapshotFlow { scrollState.maxValue }
                .collect { maxValue ->
                    try {
                        scrollState.scrollTo(maxValue)
                    } catch (e: CancellationException) {
                        currentCoroutineContext().ensureActive()
                    }
                }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .padding(horizontal = 20.dp),
    ) {
        HapHapTopBar(
            title = "회원 탈퇴",
            onBackClick = onBackClick,
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(top = 16.dp),
        ) {
            Text(
                text = "탈퇴 유의사항",
                style = HapHapTheme.typography.body.sb14,
                color = HapHapTheme.colors.gray900,
                modifier = Modifier.padding(bottom = 1.dp),
            )

            Text(
                text = "탈퇴하기 전에 꼭 확인해주세요.",
                style = HapHapTheme.typography.caption.m12,
                color = HapHapTheme.colors.gray400,
            )

            Spacer(modifier = Modifier.height(24.dp))

            LeaveNoticeCard()

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(
                color = HapHapTheme.colors.gray200,
                thickness = 1.dp,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "탈퇴 사유를 선택해주세요(필수)",
                style = HapHapTheme.typography.body.sb14,
                color = HapHapTheme.colors.gray700,
            )

            Spacer(modifier = Modifier.height(12.dp))

            LeaveReasonType.entries.forEach { reason ->
                LeaveCheckItem(
                    context = reason.text,
                    onCheckedChange = { onReasonClick(reason) },
                    checked = reason == uiState.selectedReason,
                    isEtc = reason == LeaveReasonType.ETC,
                    etcReasonState = etcReasonState,
                )
            }

            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .toastBottomInset()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                HapHapBasicButton(
                    text = "취소",
                    onClick = onBackClick,
                    modifier = Modifier.weight(1f),
                    size = ButtonSize.Medium,
                    colorType = ButtonType.Gray,
                )
                HapHapBasicButton(
                    text = "탈퇴하기",
                    onClick = onLeaveClick,
                    modifier = Modifier.weight(1f),
                    size = ButtonSize.Medium,
                    colorType = ButtonType.Primary(enabled = uiState.isButtonEnabled),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LeaveScreenPreview() {
    HapHapTheme {
        LeaveScreen(
            uiState = LeaveContract.State(),
            etcReasonState = TextFieldState(),
            onBackClick = {},
            onReasonClick = {},
            onLeaveClick = {},
        )
    }
}
