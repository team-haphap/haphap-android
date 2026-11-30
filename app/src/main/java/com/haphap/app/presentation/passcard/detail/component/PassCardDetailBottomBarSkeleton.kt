package com.haphap.app.presentation.passcard.detail.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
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
import com.haphap.app.core.extensions.toastBottomInset

@Composable
fun PassCardDetailBottomBarSkeleton(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(top = 14.dp, bottom = 9.dp)
            .toastBottomInset(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        repeat(2) {
            HapHapSkeletonBox(
                modifier = Modifier
                    .weight(1f)
                    .height(49.dp),
                shape = RoundedCornerShape(8.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PassCardDetailBottomBarSkeletonPreview() {
    HapHapTheme {
        PassCardDetailBottomBarSkeleton()
    }
}
