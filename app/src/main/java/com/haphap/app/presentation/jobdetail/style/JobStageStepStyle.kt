package com.haphap.app.presentation.jobdetail.style

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.haphap.app.R
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.presentation.jobdetail.type.JobStepStatus

data class JobStageStepStyle(
    @DrawableRes val iconRes: Int,
    val lineColor: Color,
    val numberColor: Color,
    val numberStyle: TextStyle,
    val stageNameColor: Color,
    val stageNameStyle: TextStyle,
)

@Composable
fun jobStageStepStyle(status: JobStepStatus): JobStageStepStyle {
    val isActive = status != JobStepStatus.UPCOMING

    return JobStageStepStyle(
        iconRes = when (status) {
            JobStepStatus.COMPLETED -> R.drawable.ic_job_detail_done_22
            JobStepStatus.IN_PROGRESS -> R.drawable.ic_job_detail_current_22
            JobStepStatus.UPCOMING -> R.drawable.ic_job_detail_wait_22
        },
        lineColor = if (status == JobStepStatus.COMPLETED) {
            HapHapTheme.colors.primary500
        } else {
            HapHapTheme.colors.gray100
        },
        numberColor = when (status) {
            JobStepStatus.COMPLETED -> HapHapTheme.colors.gray600
            JobStepStatus.IN_PROGRESS -> HapHapTheme.colors.primary500
            JobStepStatus.UPCOMING -> HapHapTheme.colors.gray400
        },
        numberStyle = HapHapTheme.typography.caption.r11,
        stageNameColor = if (isActive) HapHapTheme.colors.gray800 else HapHapTheme.colors.gray400,
        stageNameStyle = HapHapTheme.typography.caption.sb12,
    )
}
