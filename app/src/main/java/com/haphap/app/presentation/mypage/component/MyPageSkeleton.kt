package com.haphap.app.presentation.mypage.component

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.persistentListOf

private val myPageMenuTextWidths = persistentListOf(88.dp, 97.dp, 114.dp)

@Composable
fun MyPageSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            HapHapSkeletonBox(
                modifier = Modifier.size(50.dp),
                shape = CircleShape,
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.padding(top = 6.dp),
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

            Spacer(modifier = Modifier.weight(1f))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 65.dp, height = 24.dp),
                shape = CircleShape,
            )
        }

        HapHapSkeletonBox(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(36.dp),
            shape = RoundedCornerShape(6.dp),
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            repeat(2) {
                HapHapSkeletonBox(
                    modifier = Modifier
                        .weight(1f)
                        .height(132.dp),
                    shape = RoundedCornerShape(8.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(36.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            HapHapSkeletonBox(
                modifier = Modifier.size(width = 74.dp, height = 12.dp),
            )

            Spacer(modifier = Modifier.weight(1f))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 42.dp, height = 10.dp),
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(state = rememberScrollState(), enabled = false)
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            repeat(2) {
                MyPageApplicationCardSkeleton()
            }
        }

        Spacer(modifier = Modifier.height(50.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            myPageMenuTextWidths.forEach { width ->
                MyPageMenuSkeletonItem(textWidth = width)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageSkeletonPreview() {
    HapHapTheme {
        MyPageSkeleton()
    }
}
