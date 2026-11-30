package com.haphap.app.presentation.mypage.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun MyPageProfileSkeleton(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HapHapSkeletonBox(
            modifier = Modifier.size(50.dp),
            shape = CircleShape,
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f),
        ) {
            Row {
                HapHapSkeletonBox(
                    modifier = Modifier.size(width = 120.dp, height = 19.dp),
                )

                HapHapSkeletonBox(
                    modifier = Modifier.size(width = 20.dp, height = 19.dp),
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 100.dp, height = 10.dp),
            )
        }

        HapHapSkeletonBox(
            modifier = Modifier.size(width = 65.dp, height = 24.dp),
            shape = CircleShape,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageProfileSkeletonPreview() {
    HapHapTheme {
        MyPageProfileSkeleton()
    }
}
