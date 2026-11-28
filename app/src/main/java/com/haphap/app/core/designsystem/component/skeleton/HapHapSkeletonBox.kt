package com.haphap.app.core.designsystem.component.skeleton

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun HapHapSkeletonBox(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(4.dp),
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(HapHapTheme.colors.gray100),
    )
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun HapHapSkeletonBoxPreview() {
    HapHapTheme {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // sk_text
            HapHapSkeletonBox(
                modifier = Modifier.size(width = 131.dp, height = 10.dp),
            )

            // sk_chip
            HapHapSkeletonBox(
                modifier = Modifier.size(width = 53.dp, height = 36.dp),
                shape = CircleShape,
            )

            // sk_circle
            HapHapSkeletonBox(
                modifier = Modifier.size(50.dp),
                shape = CircleShape,
            )

            // sk_image
            HapHapSkeletonBox(
                modifier = Modifier
                    .width(155.dp)
                    .aspectRatio(155f / 74f),
                shape = RoundedCornerShape(8.dp),
            )

            // sk_block
            HapHapSkeletonBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp),
                shape = RoundedCornerShape(6.dp),
            )
        }
    }
}
