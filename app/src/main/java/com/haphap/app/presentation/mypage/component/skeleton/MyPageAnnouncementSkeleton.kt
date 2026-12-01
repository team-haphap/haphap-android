package com.haphap.app.presentation.mypage.component.skeleton

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox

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
