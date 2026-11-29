package com.haphap.app.presentation.passcard.detail.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonChipRow
import com.haphap.app.core.designsystem.theme.HapHapTheme
import kotlinx.collections.immutable.persistentListOf

private val passCardChipWidths = persistentListOf(41.dp, 53.dp, 77.dp, 102.dp, 68.dp)

@Composable
fun PassCardDetailContentSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize(),
    ) {
        Spacer(modifier = Modifier.height(18.dp))

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
        ) {
            HapHapSkeletonBox(
                modifier = Modifier.size(width = 296.dp, height = 19.dp),
            )

            Spacer(modifier = Modifier.height(12.dp))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 203.dp, height = 11.dp),
            )
        }

        Spacer(modifier = Modifier.height(23.dp))

        HapHapSkeletonChipRow(chipWidths = passCardChipWidths)

        Spacer(modifier = Modifier.height(22.dp))

        HapHapSkeletonBox(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .aspectRatio(320f / 440f),
            shape = RoundedCornerShape(8.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PassCardDetailContentSkeletonPreview() {
    HapHapTheme {
        PassCardDetailContentSkeleton()
    }
}
