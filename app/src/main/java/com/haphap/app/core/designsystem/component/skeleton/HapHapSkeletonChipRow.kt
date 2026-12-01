package com.haphap.app.core.designsystem.component.skeleton

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
fun HapHapSkeletonChipRow(
    chipWidths: ImmutableList<Dp>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(state = rememberScrollState(), enabled = false)
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        chipWidths.forEach { width ->
            HapHapSkeletonBox(
                modifier = Modifier.size(width = width, height = 36.dp),
                shape = CircleShape,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HapHapSkeletonChipRowPreview() {
    HapHapTheme {
        HapHapSkeletonChipRow(
            chipWidths = persistentListOf(36.dp, 41.dp, 41.dp, 53.dp, 41.dp, 41.dp, 82.dp, 70.dp),
        )
    }
}
