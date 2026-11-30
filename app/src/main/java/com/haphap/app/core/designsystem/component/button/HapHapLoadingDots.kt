package com.haphap.app.core.designsystem.component.button

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

private const val DOT_COUNT = 3
private const val CYCLE_DURATION_MILLIS = 750
private const val DOT_START_DELAY_MILLIS = 120
private const val DOT_RISE_MILLIS = 130
private const val DOT_BOUNCE_MILLIS = DOT_RISE_MILLIS * 2

private val DotSize = 8.dp
private val DotSpacing = 20.dp
private val DotBounceHeight = 6.dp

/**
 * 점 3개가 물결처럼 차례로 튀어 오르는 로딩 애니메이션
 *
 * 세 점이 모두 제자리로 돌아온 뒤 잠깐 쉬었다가 다시 시작합니다.
 * 점은 배치 단계에서만 움직이므로 레이아웃 크기에 영향을 주지 않습니다.
 *
 * @param modifier Modifier
 * @param color 점 색상 (기본값: white)
 */
@Composable
fun HapHapLoadingDots(
    modifier: Modifier = Modifier,
    color: Color = HapHapTheme.colors.white,
) {
    val transition = rememberInfiniteTransition(label = "loadingDots")

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(DotSpacing),
    ) {
        repeat(DOT_COUNT) { index ->
            val startMillis = index * DOT_START_DELAY_MILLIS
            val offsetY = transition.animateFloat(
                initialValue = 0f,
                targetValue = 0f,
                animationSpec = infiniteRepeatable(
                    animation = keyframes {
                        durationMillis = CYCLE_DURATION_MILLIS
                        0f at startMillis using FastOutSlowInEasing
                        -DotBounceHeight.value at startMillis + DOT_RISE_MILLIS using FastOutSlowInEasing
                        0f at startMillis + DOT_BOUNCE_MILLIS
                    },
                ),
                label = "loadingDot$index",
            )

            Box(
                modifier = Modifier
                    .offset { IntOffset(x = 0, y = offsetY.value.dp.roundToPx()) }
                    .size(DotSize)
                    .background(color = color, shape = CircleShape),
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0065FF)
@Composable
private fun HapHapLoadingDotsPreview() {
    HapHapTheme {
        HapHapLoadingDots(modifier = Modifier.padding(20.dp))
    }
}
