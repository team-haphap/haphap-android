package com.haphap.app.core.designsystem.component.circular_progress_indicator

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

private val IndicatorSize = 50.dp
private val IndicatorStrokeWidth = 5.dp

/**
 * 트랙 위에 진행 원호가 겹쳐 그려지는 원형 인디케이터.
 * @param progress null이면 무한 회전, 값이 있으면 해당 진행률만큼 채워진다.
 */
@Composable
fun HapHapCircularProgressIndicator(
    modifier: Modifier = Modifier,
    progress: (() -> Float)? = null,
) {
    val indicatorColor = HapHapTheme.colors.sub300
    val trackColor = HapHapTheme.colors.sub100

    val modifierWithTrack = modifier
        .size(IndicatorSize)
        .drawBehind {
            val stroke = IndicatorStrokeWidth.toPx()
            drawCircle(
                color = trackColor,
                radius = (size.minDimension - stroke) / 2,
                style = Stroke(width = stroke),
            )
        }

    if (progress == null) {
        CircularProgressIndicator(
            modifier = modifierWithTrack,
            color = indicatorColor,
            trackColor = Color.Transparent,
            strokeWidth = IndicatorStrokeWidth,
            strokeCap = StrokeCap.Round,
        )
    } else {
        CircularProgressIndicator(
            progress = progress,
            modifier = modifierWithTrack,
            color = indicatorColor,
            trackColor = Color.Transparent,
            strokeWidth = IndicatorStrokeWidth,
            strokeCap = StrokeCap.Round,
            gapSize = 0.dp,
        )
    }
}

@Preview
@Composable
private fun HapHapCircularProgressIndicatorPreview() {
    HapHapTheme {
        HapHapCircularProgressIndicator()
    }
}
