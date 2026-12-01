package com.haphap.app.presentation.search.component.skeleton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

private const val RECENT_KEYWORD_SKELETON_COUNT = 3

@Composable
fun SearchRecentKeywordSectionSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(top = 4.dp, bottom = 14.dp),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier.size(width = 60.dp, height = 10.dp),
        )

        Spacer(modifier = Modifier.height(13.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            repeat(RECENT_KEYWORD_SKELETON_COUNT) {
                SearchRecentKeywordSkeletonItem()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchRecentKeywordSectionSkeletonPreview() {
    HapHapTheme {
        SearchRecentKeywordSectionSkeleton(
            modifier = Modifier.padding(horizontal = 20.dp),
        )
    }
}
