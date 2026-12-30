package com.haphap.app.core.designsystem.component.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.PillChipSize

/**
 * 파란 배경의 둥근 상태칩입니다. (chip/status blue_pill)
 *
 * @param text 표시할 텍스트
 * @param size 칩 크기 (S, M, L)
 */
@Composable
fun HapHapPillChip(
    text: String,
    size: PillChipSize,
    modifier: Modifier = Modifier,
) {
    val textStyle = when (size) {
        PillChipSize.S -> HapHapTheme.typography.caption.sb10
        PillChipSize.M -> HapHapTheme.typography.body.sb14
        PillChipSize.L -> HapHapTheme.typography.caption.m12
    }

    Text(
        text = text,
        style = textStyle,
        color = HapHapTheme.colors.primary500,
        modifier = modifier
            .clip(shape = CircleShape)
            .background(HapHapTheme.colors.sub100)
            .padding(horizontal = 6.dp, vertical = 2.dp),
    )
}

@Preview
@Composable
private fun HapHapPillChipPreview() {
    HapHapTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            HapHapPillChip(text = "개발", size = PillChipSize.S)
            HapHapPillChip(text = "+32명", size = PillChipSize.M)
            HapHapPillChip(text = "서류", size = PillChipSize.L)
        }
    }
}
