package com.haphap.app.core.designsystem.component.topbar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.R
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.extensions.noRippleClickable

/**
 * 뒤로가기, 제목, 오른쪽 아이콘으로 구성된 공통 상단 바입니다.
 *
 * 좌우 여백은 호출하는 쪽에서 [modifier]로 지정합니다.
 *
 * @param onBackClick 뒤로가기 클릭 시 콜백
 * @param title 화면 제목
 * @param trailingContent 오른쪽 아이콘 (세로 영역 44)
 */
@Composable
fun HapHapTopBar(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    trailingContent: @Composable RowScope.() -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.ic_back_30),
            contentDescription = null,
            tint = HapHapTheme.colors.gray800,
            modifier = Modifier
                .noRippleClickable(onClick = onBackClick)
                .padding(vertical = 7.dp),
        )

        if (title != null) {
            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = title,
                style = HapHapTheme.typography.subtitle.b20,
                color = HapHapTheme.colors.gray800,
                modifier = Modifier.weight(1f),
            )
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }

        trailingContent()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun HapHapTopBarPreview() {
    HapHapTheme {
        Column {
            HapHapTopBar(
                title = "내 지원 내역",
                onBackClick = {},
            )

            HapHapTopBar(
                onBackClick = {},
            )
        }
    }
}
