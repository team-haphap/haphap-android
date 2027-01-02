package com.haphap.app.presentation.jobdetail.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.data.model.detail.JobStepModel
import com.haphap.app.presentation.jobdetail.style.jobStageStepStyle
import com.haphap.app.presentation.jobdetail.type.JobStepStatus
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
fun JobStageStepRow(
    steps: ImmutableList<JobStepModel>,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        items(
            items = steps,
            key = { it.stageId },
        ) { step ->
            JobStageStep(
                number = step.number,
                stageName = step.stageName,
                status = step.status,
                isLast = step.stageId == steps.last().stageId,
            )
        }
    }
}

@Composable
private fun JobStageStep(
    number: Int,
    stageName: String,
    status: JobStepStatus,
    isLast: Boolean,
    modifier: Modifier = Modifier,
) {
    val style = jobStageStepStyle(status)

    Column(
        modifier = modifier.width(80.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = ImageVector.vectorResource(style.iconRes),
                contentDescription = null,
                tint = Color.Unspecified,
            )

            if (!isLast) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(2.dp)
                        .background(color = style.lineColor),
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "${number}단계",
            style = style.numberStyle,
            color = style.numberColor,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = stageName,
            style = style.stageNameStyle,
            color = style.stageNameColor,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

    }
}

@Preview(showBackground = true)
@Composable
private fun JobStageStepRowPreview() {
    HapHapTheme {
        JobStageStepRow(
            steps = persistentListOf(
                JobStepModel(1, 1, "서류", JobStepStatus.COMPLETED),
                JobStepModel(2, 2, "서류", JobStepStatus.COMPLETED),
                JobStepModel(3, 3, "1차면접", JobStepStatus.IN_PROGRESS),
                JobStepModel(4, 2, "레퍼런스체크 (최종)", JobStepStatus.UPCOMING),
                JobStepModel(5, 2, "서류", JobStepStatus.UPCOMING),
                JobStepModel(6, 2, "서류", JobStepStatus.UPCOMING),
                JobStepModel(7, 2, "레퍼런스체크 (최종)", JobStepStatus.UPCOMING),
            ),
        )
    }
}
