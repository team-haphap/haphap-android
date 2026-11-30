package com.haphap.app.presentation.common.component

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonChipRow
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.persistentListOf

private val categoryChipWidths = persistentListOf(36.dp, 41.dp, 41.dp, 53.dp, 41.dp, 41.dp, 70.dp)

@Composable
fun HapHapCategoryChipListSkeleton(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonChipRow(
        chipWidths = categoryChipWidths,
        modifier = modifier.padding(vertical = 2.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun HapHapCategoryChipListSkeletonPreview() {
    HapHapTheme {
        HapHapCategoryChipListSkeleton()
    }
}
