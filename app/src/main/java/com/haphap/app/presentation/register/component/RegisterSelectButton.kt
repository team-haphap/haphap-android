package com.haphap.app.presentation.register.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.extensions.noRippleClickable
import com.haphap.app.presentation.register.type.RegisterSelectButtonSize

@Composable
fun RegisterSelectButton(
    text: String,
    isSelected: Boolean,
    size: RegisterSelectButtonSize,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .then(
                when (size) {
                    RegisterSelectButtonSize.Small -> Modifier.aspectRatio(104f / 64f)
                    RegisterSelectButtonSize.Big -> Modifier
                },
            )
            .background(
                color = if (isSelected) HapHapTheme.colors.sub100 else HapHapTheme.colors.gray100,
                shape = RoundedCornerShape(8.dp),
            )
            .noRippleClickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            color = if (isSelected) HapHapTheme.colors.primary500 else HapHapTheme.colors.gray400,
            style = HapHapTheme.typography.body.sb14,
            textAlign = TextAlign.Center,
            maxLines = when (size) {
                RegisterSelectButtonSize.Small -> 2
                RegisterSelectButtonSize.Big -> 1
            },
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterSelectButtonPreview() {
    HapHapTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            RegisterSelectButton(
                text = "버튼버튼버튼버튼버튼버튼버튼버튼버튼버튼버튼버튼버튼",
                isSelected = true,
                size = RegisterSelectButtonSize.Small,
                onClick = {},
                modifier = Modifier.width(104.dp),
            )
            RegisterSelectButton(
                text = "btn",
                isSelected = false,
                size = RegisterSelectButtonSize.Big,
                onClick = {},
                modifier = Modifier.width(156.dp),
            )
        }
    }
}
