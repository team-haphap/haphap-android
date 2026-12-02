package com.haphap.app.core.designsystem.component.circular_progress_indicator

import androidx.compose.foundation.layout.padding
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
private val IndicatorPadding = 4.dp
private val IndicatorStrokeWidth = 5.dp

/**
 * 트랙 위에 회전하는 원호가 겹쳐 그려지는 원형 인디케이터.
 */
@Composable
fun HapHapCircularProgressIndicator(
    modifier: Modifier = Modifier,
) {
    val trackColor = HapHapTheme.colors.sub300.copy(alpha = 0.3f)

    CircularProgressIndicator(
        modifier = modifier
            .size(IndicatorSize)
            .padding(IndicatorPadding)
            .drawBehind {
                val stroke = IndicatorStrokeWidth.toPx()
                drawCircle(
                    color = trackColor,
                    radius = (size.minDimension - stroke) / 2,
                    style = Stroke(width = stroke),
                )
            },
        color = HapHapTheme.colors.sub300,
        trackColor = Color.Transparent,
        strokeWidth = IndicatorStrokeWidth,
        strokeCap = StrokeCap.Round,
    )
}

@Preview
@Composable
private fun HapHapCircularProgressIndicatorPreview() {
    HapHapTheme {
        HapHapCircularProgressIndicator()
    }
}
