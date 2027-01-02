package com.haphap.app.presentation.calendar.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.PresentChanceType
import com.haphap.app.core.designsystem.type.toColor

@Composable
fun CalendarBottom(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Spacer(modifier = Modifier.weight(5f))

        Text(
            text = "발표 가능성",
            color = HapHapTheme.colors.gray600,
            style = HapHapTheme.typography.caption.sb12,
        )

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = "낮음",
            color = HapHapTheme.colors.gray400,
            style = HapHapTheme.typography.caption.r11,
        )

        Spacer(modifier = Modifier.width(8.dp))

        PresentChanceType.entries
            .filter { it != PresentChanceType.NONE }
            .forEach { presentChance ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(4.dp)
                        .padding(end = 3.dp)
                        .clip(shape = CircleShape)
                        .background(color = presentChance.toColor(HapHapTheme.colors)),
                )
            }

        Spacer(modifier = Modifier.width(5.dp))

        Text(
            text = "높음",
            color = HapHapTheme.colors.gray400,
            style = HapHapTheme.typography.caption.r11,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CalendarBottomPreview() {
    HapHapTheme {
        CalendarBottom()
    }
}
