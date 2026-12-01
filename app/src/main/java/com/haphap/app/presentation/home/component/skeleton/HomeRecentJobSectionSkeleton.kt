package com.haphap.app.presentation.home.component.skeleton

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun HomeRecentJobSectionSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 18.dp, bottom = 12.dp),
    ) {
        HomeSectionTitleSkeleton(
            titleWidth = 135.dp,
            subtitleWidth = 154.dp,
        )

        Spacer(modifier = Modifier.height(17.dp))

        HomeJobCardRowSkeleton()
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeRecentJobSectionSkeletonPreview() {
    HapHapTheme {
        HomeRecentJobSectionSkeleton()
    }
}
