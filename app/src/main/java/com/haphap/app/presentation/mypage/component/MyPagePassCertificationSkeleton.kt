package com.haphap.app.presentation.mypage.component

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

private const val PASS_CERTIFICATION_CARD_COUNT = 2

@Composable
fun MyPagePassCertificationSkeleton(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        repeat(PASS_CERTIFICATION_CARD_COUNT) {
            HapHapSkeletonBox(
                modifier = Modifier
                    .weight(1f)
                    .height(132.dp),
                shape = RoundedCornerShape(8.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPagePassCertificationSkeletonPreview() {
    HapHapTheme {
        MyPagePassCertificationSkeleton()
    }
}
