package com.haphap.app.presentation.home.component.skeleton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

private const val BANNER_INDICATOR_COUNT = 5

@Composable
fun HomeBannerSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        HapHapSkeletonBox(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(198.dp),
            shape = RoundedCornerShape(12.dp),
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(
                space = 6.dp,
                alignment = Alignment.CenterHorizontally,
            ),
        ) {
            repeat(BANNER_INDICATOR_COUNT) {
                HapHapSkeletonBox(
                    modifier = Modifier.size(8.dp),
                    shape = CircleShape,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeBannerSkeletonPreview() {
    HapHapTheme {
        HomeBannerSkeleton()
    }
}
