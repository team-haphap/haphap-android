package com.haphap.app.core.designsystem.component.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.InfoChipType

/**
 * 정보칩 공통 컴포넌트입니다.
 *
 * @param chipText 칩에 표시할 텍스트
 * @param type 칩 타입
 */
@Composable
fun HapHapInfoChip(
    chipText: String,
    type: InfoChipType,
    modifier: Modifier = Modifier,
) {
    val (textColor, backgroundColor) = when (type) {
        InfoChipType.EXPECTED -> HapHapTheme.colors.primary100 to HapHapTheme.colors.sub100
        InfoChipType.COUNT -> HapHapTheme.colors.gray500 to HapHapTheme.colors.gray100
        InfoChipType.CLOSED -> HapHapTheme.colors.gray400 to HapHapTheme.colors.gray100
        InfoChipType.CLOSED_DARKNESS -> HapHapTheme.colors.white to HapHapTheme.colors.gray500
    }

    Text(
        text = chipText,
        style = if(type == InfoChipType.CLOSED_DARKNESS) HapHapTheme.typography.caption.m10 else HapHapTheme.typography.caption.sb12,
        color = textColor,
        modifier = modifier
            .clip(
                shape = if (type == InfoChipType.CLOSED_DARKNESS) CircleShape
                else RoundedCornerShape(4.dp)
            )
            .background(color = backgroundColor)
            .padding(
                vertical = if (type == InfoChipType.CLOSED_DARKNESS) 2.dp else 0.dp,
                horizontal = 6.dp
            ),
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun HapHapInfoChipPreview() {
    HapHapTheme {
        Row {
            HapHapInfoChip(
                chipText = "서류 발표 예상",
                type = InfoChipType.EXPECTED,
            )

            Spacer(modifier = Modifier.width(6.dp))

            HapHapInfoChip(
                chipText = "00명 참여중",
                type = InfoChipType.COUNT,
            )

            Spacer(modifier = Modifier.width(6.dp))

            HapHapInfoChip(
                chipText = "마감",
                type = InfoChipType.CLOSED,
            )

            Spacer(modifier = Modifier.width(6.dp))

            HapHapInfoChip(
                chipText = "마감",
                type = InfoChipType.CLOSED_DARKNESS,
            )
        }
    }
}
