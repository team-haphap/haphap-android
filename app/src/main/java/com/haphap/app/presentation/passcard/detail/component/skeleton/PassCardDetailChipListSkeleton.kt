package com.haphap.app.presentation.passcard.detail.component.skeleton

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonChipRow
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.persistentListOf

private val passCardChipWidths = persistentListOf(41.dp, 53.dp, 77.dp, 102.dp, 68.dp)

@Composable
fun PassCardDetailChipListSkeleton(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonChipRow(
        chipWidths = passCardChipWidths,
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
private fun PassCardDetailChipListSkeletonPreview() {
    HapHapTheme {
        PassCardDetailChipListSkeleton()
    }
}
