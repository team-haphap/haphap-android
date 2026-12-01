package com.haphap.app.presentation.passcard.detail.component.skeleton

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun PassCardDetailTitleSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(
            start = 20.dp,
            top = 6.dp,
            end = 20.dp,
            bottom = 3.dp,
        ),
    ) {
        HapHapSkeletonBox(
            modifier = Modifier.size(width = 296.dp, height = 19.dp),
        )

        Spacer(modifier = Modifier.height(12.dp))

        HapHapSkeletonBox(
            modifier = Modifier.size(width = 203.dp, height = 11.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PassCardDetailTitleSkeletonPreview() {
    HapHapTheme {
        PassCardDetailTitleSkeleton()
    }
}
