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
import com.haphap.app.presentation.common.component.HapHapCategoryChipListSkeleton

@Composable
fun HomePopularJobSectionSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 21.dp, bottom = 15.dp),
    ) {
        HomeSectionTitleSkeleton(
            titleWidth = 244.dp,
            subtitleWidth = 199.dp,
        )

        Spacer(modifier = Modifier.height(15.dp))

        HapHapCategoryChipListSkeleton()

        Spacer(modifier = Modifier.height(14.dp))

        HomeJobCardRowSkeleton()
    }
}

@Preview(showBackground = true)
@Composable
private fun HomePopularJobSectionSkeletonPreview() {
    HapHapTheme {
        HomePopularJobSectionSkeleton()
    }
}
