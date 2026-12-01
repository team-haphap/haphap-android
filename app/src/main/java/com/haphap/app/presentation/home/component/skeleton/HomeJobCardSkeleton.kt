package com.haphap.app.presentation.home.component.skeleton

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun HomeJobCardSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.width(155.dp),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(155f / 74f),
            shape = RoundedCornerShape(4.dp),
        )

        Spacer(modifier = Modifier.height(6.dp))

        HapHapSkeletonBox(
            modifier = Modifier.size(width = 123.dp, height = 17.dp),
            shape = CircleShape,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Column(
            modifier = Modifier.padding(start = 4.dp),
        ) {
            HapHapSkeletonBox(
                modifier = Modifier.size(width = 37.dp, height = 12.dp),
            )

            Spacer(modifier = Modifier.height(10.dp))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 124.dp, height = 10.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeJobCardSkeletonPreview() {
    HapHapTheme {
        HomeJobCardSkeleton()
    }
}
