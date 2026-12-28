package com.haphap.app.core.designsystem.component.circular_progress_indicator

import android.os.SystemClock
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private val IndicatorAreaHeight = 90.dp
private val MaxPullOffset = 116.dp
private val RefreshThreshold = 120.dp
private const val MinRefreshingDurationMillis = 1_000L

/**
 * 당기면 콘텐츠가 아래로 밀리고, 생긴 공간에 인디케이터가 나타나는 PullToRefresh.
 * 인디케이터는 당기는 동안 계속 회전하고, 새로고침이 빨리 끝나도(실패 포함) 최소 1초간 노출된다.
 * [content]는 반드시 스크롤 가능한 컴포저블(LazyColumn, verticalScroll 등)이어야 한다.
 */
@Composable
fun HapHapPullToRefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    state: PullToRefreshState = rememberPullToRefreshState(),
    content: @Composable () -> Unit,
) {
    var isIndicatorVisible by remember { mutableStateOf(isRefreshing) }
    var visibleUntil by remember { mutableLongStateOf(0L) }

    val density = LocalDensity.current
    val indicatorAreaHeightPx = with(density) { IndicatorAreaHeight.toPx() }
    val maxPullOffsetPx = with(density) { MaxPullOffset.toPx() }
    val pullOffsetPx = {
        (state.distanceFraction * indicatorAreaHeightPx).coerceAtMost(maxPullOffsetPx)
    }

    val blockNestedScroll = remember {
        object : NestedScrollConnection {
            var hasListScrolled = false

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                if (source == NestedScrollSource.UserInput && consumed.y != 0f) hasListScrolled =
                    true
                return if (hasListScrolled) available else Offset.Zero
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                hasListScrolled = false
                return Velocity.Zero
            }
        }
    }

    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            visibleUntil = SystemClock.uptimeMillis() + MinRefreshingDurationMillis
            isIndicatorVisible = true
        } else if (isIndicatorVisible) {
            delay((visibleUntil - SystemClock.uptimeMillis()).milliseconds)
            isIndicatorVisible = false
        }
    }

    Box(
        modifier = modifier
            .clipToBounds()
            .pullToRefresh(
                state = state,
                isRefreshing = isIndicatorVisible,
                onRefresh = onRefresh,
                threshold = RefreshThreshold,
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
            HapHapCircularProgressIndicator()
        }

        Box(
            modifier = Modifier
                .nestedScroll(blockNestedScroll)
                .graphicsLayer {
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
