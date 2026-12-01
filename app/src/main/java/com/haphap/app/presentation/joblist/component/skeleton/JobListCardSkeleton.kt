package com.haphap.app.presentation.joblist.component.skeleton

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
fun JobListCardSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(bottom = 8.dp),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(155f / 74f),
            shape = RoundedCornerShape(8.dp),
        )

        Spacer(modifier = Modifier.height(8.dp))

        HapHapSkeletonBox(
            modifier = Modifier
                .padding(start = 10.dp)
                .size(width = 67.dp, height = 17.dp),
            shape = CircleShape,
        )

        Spacer(modifier = Modifier.height(8.dp))

        HapHapSkeletonBox(
            modifier = Modifier
                .padding(start = 10.dp)
                .size(width = 36.dp, height = 13.dp),
        )

        Spacer(modifier = Modifier.height(9.dp))

        HapHapSkeletonBox(
            modifier = Modifier
                .padding(start = 10.dp, end = 22.dp)
                .fillMaxWidth()
                .height(11.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun JobListCardSkeletonPreview() {
    HapHapTheme {
        JobListCardSkeleton(modifier = Modifier.width(155.dp))
    }
}
