package com.haphap.app.core.designsystem.component.skeleton

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun HapHapSkeletonPointChip(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonBox(
        modifier = modifier.size(width = 65.dp, height = 24.dp),
        shape = CircleShape,
    )
}

@Preview(showBackground = true)
@Composable
private fun HapHapSkeletonPointChipPreview() {
    HapHapTheme {
        HapHapSkeletonPointChip()
    }
}
