package com.haphap.app.presentation.common.component

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonChipRow
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

private val defaultCategoryChipWidths = persistentListOf(36.dp, 41.dp, 41.dp, 53.dp, 41.dp, 41.dp, 70.dp)

@Composable
fun HapHapCategoryChipListSkeleton(
    modifier: Modifier = Modifier,
    chipWidths: ImmutableList<Dp> = defaultCategoryChipWidths,
) {
    HapHapSkeletonChipRow(
        chipWidths = chipWidths,
        modifier = modifier.padding(top = 4.dp, bottom = 2.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun HapHapCategoryChipListSkeletonPreview() {
    HapHapTheme {
        HapHapCategoryChipListSkeleton()
    }
}
