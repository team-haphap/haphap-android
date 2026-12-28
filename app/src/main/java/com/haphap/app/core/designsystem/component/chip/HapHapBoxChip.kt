package com.haphap.app.core.designsystem.component.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.BoxChipColor

/**
 * 모서리가 각진 상태칩입니다. (chip/status box)
 *
 * @param text 표시할 텍스트
 * @param color 칩 색상 (Blue, Gray, LightGray, DarkGray)
 */
@Composable
fun HapHapBoxChip(
    text: String,
    color: BoxChipColor,
    modifier: Modifier = Modifier,
) {
    val (textColor, backgroundColor) = when (color) {
        BoxChipColor.Blue -> HapHapTheme.colors.primary100 to HapHapTheme.colors.sub100
        BoxChipColor.Gray -> HapHapTheme.colors.gray500 to HapHapTheme.colors.gray100
        BoxChipColor.LightGray -> HapHapTheme.colors.gray400 to HapHapTheme.colors.gray100
        BoxChipColor.DarkGray -> HapHapTheme.colors.white to HapHapTheme.colors.gray500
    }

    val verticalPadding = when (color) {
        BoxChipColor.Gray -> 0.dp
        else -> 2.dp
    }

    Text(
        text = text,
        style = HapHapTheme.typography.caption.sb12,
        color = textColor,
        modifier = modifier
            .clip(shape = RoundedCornerShape(4.dp))
            .background(color = backgroundColor)
            .padding(horizontal = 6.dp, vertical = verticalPadding),
    )
}

@Preview(showBackground = true)
@Composable
private fun HapHapBoxChipPreview() {
    HapHapTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            HapHapBoxChip(text = "서류 발표 예상", color = BoxChipColor.Blue)
            HapHapBoxChip(text = "00명 참여중", color = BoxChipColor.Gray)
            HapHapBoxChip(text = "마감", color = BoxChipColor.LightGray)
            HapHapBoxChip(text = "마감", color = BoxChipColor.DarkGray)
        }
    }
}
