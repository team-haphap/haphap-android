package com.haphap.app.presentation.search.component.skeleton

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

private const val POPULAR_KEYWORD_SKELETON_COUNT = 10

@Composable
fun SearchPopularKeywordSectionSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(top = 4.dp),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .size(width = 98.dp, height = 10.dp),
        )

        Spacer(modifier = Modifier.height(11.dp))

        repeat(POPULAR_KEYWORD_SKELETON_COUNT) {
            SearchPopularKeywordSkeletonItem()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchPopularKeywordSectionSkeletonPreview() {
    HapHapTheme {
        SearchPopularKeywordSectionSkeleton()
    }
}
