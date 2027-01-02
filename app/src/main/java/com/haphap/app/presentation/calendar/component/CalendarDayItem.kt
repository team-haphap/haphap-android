package com.haphap.app.presentation.calendar.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.PresentChanceType
import com.haphap.app.core.designsystem.type.toColor
import com.haphap.app.core.extensions.noRippleClickable
import com.haphap.app.presentation.calendar.type.DayType
import java.time.LocalDate

@Composable
fun CalendarDayItem(
    day: LocalDate,
    dayType: DayType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (dayType !is DayType.InMonth) {
        Spacer(modifier = modifier.height(44.dp))
        return
    }

    Column(
        modifier = modifier
            .height(44.dp)
            .noRippleClickable(onClick = onClick)
            .padding(top = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(shape = CircleShape)
                .background(color = if (dayType.isSelected) HapHapTheme.colors.primary500 else Color.Transparent),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = day.dayOfMonth.toString(),
                style = if (dayType.isToday && !dayType.isSelected) HapHapTheme.typography.body.b14 else HapHapTheme.typography.body.m14,
                color = when {
                    dayType.isSelected -> HapHapTheme.colors.white
                    dayType.isToday -> HapHapTheme.colors.primary500
                    else -> HapHapTheme.colors.gray700
                },
            )
        }

        if (!dayType.isSelected && dayType.likelihood != PresentChanceType.NONE) {
            Spacer(modifier = Modifier.height(3.dp))
            Box(
                modifier = Modifier
                    .size(width = 16.dp, height = 4.dp)
                    .clip(shape = CircleShape)
                    .background(color = dayType.likelihood.toColor(HapHapTheme.colors)),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CalendarDayItemPreview() {
    HapHapTheme {
        Row {
            CalendarDayItem(
                day = LocalDate.of(2024, 1, 1),
                dayType = DayType.OutMonth,
                onClick = {},
                modifier = Modifier.weight(1f),
            )
            CalendarDayItem(
                day = LocalDate.of(2024, 1, 2),
                dayType = DayType.InMonth(),
                onClick = {},
                modifier = Modifier.weight(1f),
            )
            CalendarDayItem(
                day = LocalDate.of(2024, 1, 3),
                dayType = DayType.InMonth(likelihood = PresentChanceType.LOW, isToday = true),
                onClick = {},
                modifier = Modifier.weight(1f),
            )
            CalendarDayItem(
                day = LocalDate.of(2024, 1, 4),
                dayType = DayType.InMonth(isSelected = true),
                onClick = {},
                modifier = Modifier.weight(1f),
            )
            CalendarDayItem(
                day = LocalDate.of(2024, 1, 5),
                dayType = DayType.InMonth(likelihood = PresentChanceType.HIGH),
                onClick = {},
                modifier = Modifier.weight(1f),
            )
            CalendarDayItem(
                day = LocalDate.of(2024, 1, 6),
                dayType = DayType.InMonth(likelihood = PresentChanceType.VERY_LOW),
                onClick = {},
                modifier = Modifier.weight(1f),
            )
            CalendarDayItem(
                day = LocalDate.of(2024, 1, 7),
                dayType = DayType.InMonth(
                    likelihood = PresentChanceType.VERY_HIGH,
                    isSelected = false
                ),
                onClick = {},
                modifier = Modifier.weight(1f),
            )
        }
    }
}
