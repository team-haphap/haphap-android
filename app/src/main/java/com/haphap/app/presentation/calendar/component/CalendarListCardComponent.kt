package com.haphap.app.presentation.calendar.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.chip.HapHapPillChip
import com.haphap.app.core.designsystem.component.image.UrlImage
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.PillChipSize
import com.haphap.app.core.extensions.noRippleClickable

@Composable
fun CalendarListCardComponent(
    title: String,
    stage: String,
    imageUrl: String,
    companyName: String,
    category: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(8.dp))
            .background(color = HapHapTheme.colors.gray100)
            .noRippleClickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        UrlImage(
            url = imageUrl,
            contentDescription = null,
            modifier = Modifier
                .size(54.dp)
                .clip(shape = RoundedCornerShape(6.dp))
                .background(color = HapHapTheme.colors.white)
                .border(
                    width = 1.dp,
                    color = HapHapTheme.colors.gray100,
                    shape = RoundedCornerShape(6.dp),
                ),
        )

        Spacer(modifier = Modifier.width(6.dp))

        CalendarListCardContent(
            title = title,
            stage = stage,
            companyName = companyName,
            category = category,
            modifier = Modifier.weight(1f),
        )

        Spacer(modifier = Modifier.width(12.dp))

        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.ic_arrow_right_20),
            contentDescription = null,
            tint = HapHapTheme.colors.gray500,
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
private fun CalendarListCardContent(
    title: String,
    stage: String,
    companyName: String,
    category: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = companyName,
                style = HapHapTheme.typography.caption.m12,
                color = HapHapTheme.colors.gray700,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false),
            )

            HapHapPillChip(
                text = category,
                size = PillChipSize.S,
            )
        }

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = title,
            style = HapHapTheme.typography.body.sb14,
            color = HapHapTheme.colors.gray700,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

        Text(
            text = "[$stage] 발표 예상",
            style = HapHapTheme.typography.caption.r10,
            color = HapHapTheme.colors.gray600,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun CalendarListCardComponentPreview() {
    HapHapTheme {
        CalendarListCardComponent(
            title = "2026 신입 개발자 공개채용 2026 신입 개발자 공개채용",
            stage = "서류",
            companyName = "카카오",
            category = "개발/데이터",
            imageUrl = "",
            onClick = {},
            modifier = Modifier.padding(20.dp),
        )
    }
}
