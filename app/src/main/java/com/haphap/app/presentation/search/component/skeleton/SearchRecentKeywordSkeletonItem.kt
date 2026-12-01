package com.haphap.app.presentation.search.component.skeleton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun SearchRecentKeywordSkeletonItem(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HapHapSkeletonBox(
            modifier = Modifier.size(width = 119.dp, height = 12.dp),
        )

        Spacer(modifier = Modifier.weight(1f))

        HapHapSkeletonBox(
            modifier = Modifier.size(width = 30.dp, height = 10.dp),
        )

        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_delete_36),
            contentDescription = null,
            tint = HapHapTheme.colors.gray200,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchRecentKeywordSkeletonItemPreview() {
    HapHapTheme {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            repeat(3) {
                SearchRecentKeywordSkeletonItem()
            }
        }
    }
}
