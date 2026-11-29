package com.haphap.app.presentation.search.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun SearchSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
        ) {
            HapHapSkeletonBox(
                modifier = Modifier.size(width = 60.dp, height = 10.dp),
            )

            Spacer(modifier = Modifier.height(13.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                repeat(3) {
                    SearchRecentKeywordSkeletonItem()
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 98.dp, height = 10.dp),
            )
        }

        Spacer(modifier = Modifier.height(11.dp))

        repeat(10) {
            SearchPopularKeywordSkeletonItem()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchDefaultSkeletonPreview() {
    HapHapTheme {
        SearchSkeleton()
    }
}
