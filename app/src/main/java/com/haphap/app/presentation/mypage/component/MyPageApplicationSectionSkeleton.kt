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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

private const val APPLICATION_CARD_SKELETON_COUNT = 2

@Composable
fun MyPageApplicationSectionSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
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

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(state = rememberScrollState(), enabled = false)
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            repeat(APPLICATION_CARD_SKELETON_COUNT) {
                MyPageApplicationCardSkeleton()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageApplicationSectionSkeletonPreview() {
    HapHapTheme {
        MyPageApplicationSectionSkeleton()
    }
}
