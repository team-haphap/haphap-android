package com.haphap.app.core.designsystem.component.skeleton

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun HapHapSkeletonOutlinedBox(
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape,
    content: @Composable BoxScope.() -> Unit = {},
) {
    Box(
        modifier = modifier.border(
            width = 1.dp,
            color = HapHapTheme.colors.gray100,
            shape = shape,
        ),
        content = content,
    )
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun HapHapSkeletonOutlinedBoxPreview() {
    HapHapTheme {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // 기본
            HapHapSkeletonOutlinedBox(
                modifier = Modifier.size(width = 155.dp, height = 74.dp),
            )

            // 공고 리스트 카드 하단
            HapHapSkeletonOutlinedBox(
                modifier = Modifier.size(width = 155.dp, height = 74.dp),
                shape = RoundedCornerShape(
                    topStart = 0.dp,
                    topEnd = 0.dp,
                    bottomStart = 8.dp,
                    bottomEnd = 8.dp,
                ),
            ) {
                Column(
                    modifier = Modifier.padding(start = 12.dp, top = 12.dp, end = 12.dp)
                ) {
                    HapHapSkeletonBox(Modifier.size(width = 40.dp, height = 12.dp))

                    Spacer(Modifier.height(10.dp))

                    HapHapSkeletonBox(
                        Modifier
                            .fillMaxWidth()
                            .height(10.dp),
                    )
                }
            }

            // 마이페이지 카드
            HapHapSkeletonOutlinedBox(
                modifier = Modifier.size(width = 289.dp, height = 88.dp),
                shape = RoundedCornerShape(12.dp),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    HapHapSkeletonBox(Modifier.size(width = 163.dp, height = 12.dp))

                    Spacer(Modifier.height(8.dp))

                    HapHapSkeletonBox(Modifier.size(width = 73.dp, height = 9.dp))
                }
            }
        }
    }
}
