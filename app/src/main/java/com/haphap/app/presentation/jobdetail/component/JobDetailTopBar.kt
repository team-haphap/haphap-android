package com.haphap.app.presentation.jobdetail.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.topbar.HapHapTopBar
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.extensions.noRippleClickable

@Composable
fun JobDetailTopBar(
    onBackClick: () -> Unit,
    onScrapClick: () -> Unit,
    onAlarmClick: () -> Unit,
    modifier: Modifier = Modifier,
    isScrapActive: Boolean = false,
    isAlarmActive: Boolean = false,
) {
    val scrapIconRes = if (isScrapActive) {
        R.drawable.ic_top_bar_scrap_selected_44
    } else {
        R.drawable.ic_top_bar_scrap_default_44
    }

    val alarmIconRes = if (isAlarmActive) {
        R.drawable.ic_top_bar_alarm_selected_44
    } else {
        R.drawable.ic_top_bar_alarm_default_44
    }

    HapHapTopBar(
        onBackClick = onBackClick,
        modifier = modifier
            .background(HapHapTheme.colors.white)
            .padding(horizontal = 20.dp),
        trailingContent = {
            Icon(
                imageVector = ImageVector.vectorResource(id = scrapIconRes),
                contentDescription = null,
                tint = if (isScrapActive) HapHapTheme.colors.subred else HapHapTheme.colors.gray700,
                modifier = Modifier
                    .size(44.dp)
                    .noRippleClickable(onClick = onScrapClick),
            )

            Icon(
                imageVector = ImageVector.vectorResource(id = alarmIconRes),
                contentDescription = null,
                tint = HapHapTheme.colors.gray700,
                modifier = Modifier
                    .size(44.dp)
                    .noRippleClickable(onClick = onAlarmClick),
            )
        },
    )
}

@Preview(showBackground = true)
@Composable
private fun JobDetailTopBarPreview() {
    HapHapTheme {
        JobDetailTopBar(
            onBackClick = {},
            onScrapClick = {},
            onAlarmClick = {},
        )
    }
}
