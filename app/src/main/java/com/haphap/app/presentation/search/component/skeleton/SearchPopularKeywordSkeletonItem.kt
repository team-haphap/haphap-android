package com.haphap.app.presentation.search.component.skeleton

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun SearchPopularKeywordSkeletonItem(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.padding(start = 24.dp, top = 12.dp, bottom = 12.dp),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier.size(width = 16.dp, height = 12.dp),
        )

        Spacer(modifier = Modifier.width(10.dp))

        HapHapSkeletonBox(
            modifier = Modifier.size(width = 119.dp, height = 12.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchPopularKeywordSkeletonItemPreview() {
    HapHapTheme {
        Column {
            repeat(3) {
                SearchPopularKeywordSkeletonItem()
            }
        }
    }
}
