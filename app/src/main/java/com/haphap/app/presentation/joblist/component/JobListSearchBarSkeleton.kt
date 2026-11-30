package com.haphap.app.presentation.joblist.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun JobListSearchBarSkeleton(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonBox(
        modifier = modifier
            .fillMaxWidth()
            .height(42.dp),
        shape = RoundedCornerShape(8.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun JobListSearchBarSkeletonPreview() {
    HapHapTheme {
        JobListSearchBarSkeleton(
            modifier = Modifier.padding(horizontal = 20.dp),
        )
    }
}
