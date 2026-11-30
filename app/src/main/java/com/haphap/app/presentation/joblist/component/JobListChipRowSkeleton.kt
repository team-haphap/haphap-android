package com.haphap.app.presentation.joblist.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonChipRow
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.persistentListOf

private val jobListChipWidths = persistentListOf(36.dp, 41.dp, 41.dp, 53.dp, 41.dp, 41.dp, 82.dp)

@Composable
fun JobListChipRowSkeleton(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonChipRow(
        chipWidths = jobListChipWidths,
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
private fun JobListChipRowSkeletonPreview() {
    HapHapTheme {
        JobListChipRowSkeleton()
    }
}
