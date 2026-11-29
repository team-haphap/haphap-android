package com.haphap.app.presentation.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonBox
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonChipRow
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.extensions.noRippleClickable
import kotlinx.collections.immutable.persistentListOf

private val homeChipWidths = persistentListOf(36.dp, 41.dp, 41.dp, 53.dp, 41.dp, 41.dp, 70.dp)

@Composable
fun HomeSkeleton(
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = HapHapTheme.colors.white),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_text_logo),
                contentDescription = null,
                modifier = Modifier.height(20.dp),
            )

            Spacer(modifier = Modifier.weight(1f))

            HapHapSkeletonBox(
                modifier = Modifier.size(width = 65.dp, height = 24.dp),
                shape = CircleShape,
            )

            Spacer(modifier = Modifier.width(6.dp))

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_bottom_bar_my_24),
                contentDescription = "프로필",
                tint = HapHapTheme.colors.gray500,
                modifier = Modifier
                    .size(24.dp)
                    .noRippleClickable(onClick = onProfileClick),
            )
        }

        HapHapSkeletonBox(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 10.dp)
                .fillMaxWidth()
                .height(42.dp),
            shape = RoundedCornerShape(8.dp),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(state = rememberScrollState(), enabled = false),
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            HapHapSkeletonBox(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
                    .height(198.dp),
                shape = RoundedCornerShape(12.dp),
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
            ) {
                repeat(5) {
                    HapHapSkeletonBox(
                        modifier = Modifier.size(8.dp),
                        shape = CircleShape,
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            HomeSectionTitleSkeleton(
                titleWidth = 135.dp,
                subtitleWidth = 154.dp,
            )

            Spacer(modifier = Modifier.height(17.dp))

            HomeJobCardRowSkeleton()

            Spacer(modifier = Modifier.height(45.dp))

            HomeSectionTitleSkeleton(
                titleWidth = 244.dp,
                subtitleWidth = 199.dp,
            )

            Spacer(modifier = Modifier.height(17.dp))

            HapHapSkeletonChipRow(chipWidths = homeChipWidths)

            Spacer(modifier = Modifier.height(16.dp))

            HomeJobCardRowSkeleton()

            Spacer(modifier = Modifier.height(27.dp))

            HapHapSkeletonBox(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
                    .height(107.dp),
                shape = RoundedCornerShape(8.dp),
            )

            Spacer(modifier = Modifier.height(64.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeSkeletonPreview() {
    HapHapTheme {
        HomeSkeleton(
            onProfileClick = {},
        )
    }
}
