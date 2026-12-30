package com.haphap.app.presentation.leave.component

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.presentation.leave.type.LeaveNoticeType

@Composable
fun LeaveNoticeCard(
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(320f / 244f)
            .clip(RoundedCornerShape(12.dp))
            .background(HapHapTheme.colors.gray100),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            LeaveNoticeType.entries.forEachIndexed { index, notice ->
                LeaveNoticeItem(
                    number = index + 1,
                    title = notice.title,
                    description = notice.description,
                )
            }
        }

        LeaveNoticeScrollbar(
            scrollState = scrollState,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 8.dp, bottom = 8.dp, end = 6.dp),
        )
    }
}

@Composable
private fun LeaveNoticeItem(
    number: Int,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = "$number.",
            style = HapHapTheme.typography.body.sb13,
            color = HapHapTheme.colors.primary500,
            modifier = Modifier.width(14.dp),
        )
        
        Spacer(modifier = Modifier.width(4.dp))

        Column(
            modifier = Modifier.weight(1f),
        ) {
            Text(
                text = title,
                style = HapHapTheme.typography.body.sb13,
                color = HapHapTheme.colors.gray900,
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                style = HapHapTheme.typography.caption.r12,
                color = HapHapTheme.colors.gray500,
            )
        }
    }
}

@Composable
private fun LeaveNoticeScrollbar(
    scrollState: ScrollState,
    modifier: Modifier = Modifier,
) {
    val thumbColor = HapHapTheme.colors.gray300

    Box(
        modifier = modifier
            .fillMaxHeight()
            .width(4.dp)
            .drawBehind {
                if (scrollState.maxValue == 0) return@drawBehind

                val viewportHeight = scrollState.viewportSize.toFloat()
                val thumbHeight = size.height * viewportHeight / (viewportHeight + scrollState.maxValue)
                val progress = scrollState.value.toFloat() / scrollState.maxValue

                drawRoundRect(
                    color = thumbColor,
                    topLeft = Offset(x = 0f, y = (size.height - thumbHeight) * progress),
                    size = Size(width = size.width, height = thumbHeight),
                    cornerRadius = CornerRadius(2.dp.toPx()),
                )
            },
    )
}

@Preview(showBackground = true)
@Composable
private fun LeaveNoticeCardPreview() {
    HapHapTheme {
        LeaveNoticeCard(
            modifier = Modifier.padding(20.dp),
        )
    }
}
