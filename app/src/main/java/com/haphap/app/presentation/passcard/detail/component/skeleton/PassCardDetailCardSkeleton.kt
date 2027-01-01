package com.haphap.app.presentation.passcard.detail.component.skeleton

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun PassCardDetailCardSkeleton(
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(20.dp)
    val lineShape = RoundedCornerShape(4.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .padding(bottom = 20.dp)
            .aspectRatio(296f / 500f)
            .dropShadow(
                shape = cardShape,
                shadow = Shadow(
                    radius = 24.dp,
                    spread = 0.dp,
                    offset = DpOffset(x = 0.dp, y = 8.dp),
                    color = HapHapTheme.colors.sub400.copy(alpha = 0.1f),
                ),
            )
            .background(color = HapHapTheme.colors.white, shape = cardShape),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier
                .padding(start = 12.dp, end = 12.dp, top = 12.dp)
                .fillMaxWidth()
                .aspectRatio(272f / 276f),
            shape = RoundedCornerShape(14.dp),
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 24.dp),
        ) {
            Spacer(modifier = Modifier.weight(21f))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 72.dp, height = 22.dp),
                shape = lineShape,
            )

            Spacer(modifier = Modifier.weight(20f))

            HapHapSkeletonBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp),
                shape = lineShape,
            )

            Spacer(modifier = Modifier.weight(11f))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 190.dp, height = 14.dp),
                shape = lineShape,
            )

            Spacer(modifier = Modifier.weight(47f))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 45.dp, height = 11.dp),
                shape = lineShape,
            )

            Spacer(modifier = Modifier.weight(8f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                HapHapSkeletonBox(
                    modifier = Modifier.size(width = 49.dp, height = 16.dp),
                    shape = lineShape,
                )

                HapHapSkeletonBox(
                    modifier = Modifier.size(width = 70.dp, height = 12.dp),
                    shape = lineShape,
                )
            }

            Spacer(modifier = Modifier.weight(28f))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PassCardDetailCardSkeletonPreview() {
    HapHapTheme {
        PassCardDetailCardSkeleton()
    }
}
