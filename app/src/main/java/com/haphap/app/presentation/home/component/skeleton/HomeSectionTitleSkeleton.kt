package com.haphap.app.presentation.home.component.skeleton

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun HomeSectionTitleSkeleton(
    titleWidth: Dp,
    subtitleWidth: Dp,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(horizontal = 20.dp),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier.size(width = titleWidth, height = 17.dp),
        )

        Spacer(modifier = Modifier.height(11.dp))

        HapHapSkeletonBox(
            modifier = Modifier.size(width = subtitleWidth, height = 10.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeSectionTitleSkeletonPreview() {
    HapHapTheme {
        HomeSectionTitleSkeleton(
            titleWidth = 135.dp,
            subtitleWidth = 154.dp,
        )
    }
}
