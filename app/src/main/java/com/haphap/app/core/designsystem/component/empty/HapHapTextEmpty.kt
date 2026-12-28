package com.haphap.app.core.designsystem.component.empty

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.haphap.app.core.designsystem.theme.HapHapTheme

/**
 * 문구만 있는 빈 화면입니다.
 *
 * @param text 표시할 문구
 */
@Composable
fun HapHapTextEmpty(
    text: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = HapHapTheme.typography.caption.sb12,
            color = HapHapTheme.colors.gray400,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun HapHapTextEmptyPreview() {
    HapHapTheme {
        HapHapTextEmpty(
            text = "찜한 공고가 아직 없어요",
        )
    }
}
