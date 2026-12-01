package com.haphap.app.presentation.joblist.component.skeleton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

private const val JOB_LIST_CARD_SKELETON_COUNT = 6

@Composable
fun JobListGridSkeleton(
    modifier: Modifier = Modifier,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.padding(top = 2.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        userScrollEnabled = false,
    ) {
        items(count = JOB_LIST_CARD_SKELETON_COUNT) {
            JobListCardSkeleton()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun JobListGridSkeletonPreview() {
    HapHapTheme {
        JobListGridSkeleton(
            modifier = Modifier.padding(horizontal = 20.dp),
        )
    }
}
