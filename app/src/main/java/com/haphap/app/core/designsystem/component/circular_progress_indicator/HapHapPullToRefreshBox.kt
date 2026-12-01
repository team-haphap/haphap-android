package com.haphap.app.core.designsystem.component.circular_progress_indicator

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

private val IndicatorAreaHeight = 90.dp
private val MaxPullOffset = 116.dp

/**
 * 당기면 콘텐츠가 아래로 밀리고, 생긴 공간에 인디케이터가 나타나는 PullToRefresh.
 * [content]는 반드시 스크롤 가능한 컴포저블(LazyColumn, verticalScroll 등)이어야 한다.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HapHapPullToRefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    state: PullToRefreshState = rememberPullToRefreshState(),
    content: @Composable () -> Unit,
) {
    val density = LocalDensity.current
    val indicatorAreaHeightPx = with(density) { IndicatorAreaHeight.toPx() }
    val maxPullOffsetPx = with(density) { MaxPullOffset.toPx() }
    val pullOffsetPx = {
        (state.distanceFraction * indicatorAreaHeightPx).coerceAtMost(maxPullOffsetPx)
    }

    Box(
        modifier = modifier
            .clipToBounds()
            .pullToRefresh(
                state = state,
                isRefreshing = isRefreshing,
                onRefresh = onRefresh,
                threshold = IndicatorAreaHeight,
            ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(IndicatorAreaHeight)
                .graphicsLayer {
                    alpha = state.distanceFraction.coerceIn(0f, 1f)
                    translationY = (pullOffsetPx() - indicatorAreaHeightPx).coerceAtLeast(0f)
                },
            contentAlignment = Alignment.Center,
        ) {
            HapHapCircularProgressIndicator(
                progress = if (isRefreshing) {
                    null
                } else {
                    { state.distanceFraction.coerceIn(0f, 1f) }
                },
            )
        }

        Box(
            modifier = Modifier.graphicsLayer {
                translationY = pullOffsetPx()
            },
        ) {
            content()
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun HapHapPullToRefreshBoxPreview() {
    HapHapTheme {
        HapHapPullToRefreshBox(
            isRefreshing = true,
            onRefresh = {},
            modifier = Modifier.fillMaxSize(),
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(20) { index ->
                    Text(
                        text = "Item $index",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
    }
}
