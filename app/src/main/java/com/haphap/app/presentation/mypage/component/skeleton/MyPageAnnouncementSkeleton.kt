package com.haphap.app.presentation.mypage.component.skeleton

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
fun MyPageAnnouncementSkeleton(
    modifier: Modifier = Modifier,
) {
    HapHapSkeletonBox(
        modifier = modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .height(36.dp),
        shape = RoundedCornerShape(6.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun MyPageAnnouncementSkeletonPreview() {
    HapHapTheme {
        MyPageAnnouncementSkeleton()
    }
}
