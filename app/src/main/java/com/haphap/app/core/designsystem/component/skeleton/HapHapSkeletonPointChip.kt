package com.haphap.app.core.designsystem.component.skeleton

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HapHapSkeletonPointChip(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonBox(
        modifier = modifier.size(width = 65.dp, height = 24.dp),
        shape = CircleShape,
    )
}
