package com.haphap.app.presentation.mypage.component.skeleton

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonOutlinedBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun MyPageApplicationCardSkeleton(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonOutlinedBox(
        modifier = modifier.size(width = 289.dp, height = 88.dp),
        shape = RoundedCornerShape(12.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
            ) {
                HapHapSkeletonBox(
                    modifier = Modifier.size(width = 163.dp, height = 12.dp),
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row {
                    HapHapSkeletonBox(
                        modifier = Modifier.size(width = 57.dp, height = 17.dp),
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    HapHapSkeletonBox(
                        modifier = Modifier.size(width = 75.dp, height = 17.dp),
                    )
                }

                Spacer(modifier = Modifier.height(11.dp))

                HapHapSkeletonBox(
                    modifier = Modifier.size(width = 73.dp, height = 9.dp),
                )
            }

            HapHapSkeletonBox(
                modifier = Modifier.size(64.dp),
                shape = RoundedCornerShape(8.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageApplicationCardSkeletonPreview() {
    HapHapTheme {
        MyPageApplicationCardSkeleton()
    }
}
