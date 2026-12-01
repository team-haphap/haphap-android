package com.haphap.app.presentation.passcard.detail.component.skeleton

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun PassCardDetailCardSkeleton(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonBox(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 24.dp)
            .aspectRatio(320f / 440f),
        shape = RoundedCornerShape(20.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun PassCardDetailCardSkeletonPreview() {
    HapHapTheme {
        PassCardDetailCardSkeleton()
    }
}
