package com.haphap.app.presentation.home.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonChipRow
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.persistentListOf

private val homeChipWidths = persistentListOf(36.dp, 41.dp, 41.dp, 53.dp, 41.dp, 41.dp, 70.dp)

@Composable
fun HomePopularJobSectionSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
    ) {
        HomeSectionTitleSkeleton(
            titleWidth = 244.dp,
            subtitleWidth = 199.dp,
        )

        Spacer(modifier = Modifier.height(12.dp))

        HapHapSkeletonChipRow(chipWidths = homeChipWidths)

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
