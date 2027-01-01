package com.haphap.app.core.designsystem.component.error

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.topbar.HapHapTopBar
import com.haphap.app.core.designsystem.theme.HapHapTheme

/**
 * 에러 처리 뷰 공통 컴포넌트입니다.
 *
 * 데이터 조회에 실패했을 때 화면 본문 대신 표시하며,
 * 뒤로가기 TopBar를 포함합니다.
 *
 * @param onBackClick 뒤로가기 클릭 시 동작
 */

@Composable
fun HapHapErrorView(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = HapHapTheme.colors.white),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        HapHapTopBar(
            onBackClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
        )

        Spacer(modifier = Modifier.weight(157f))

        Text(
            text = "문제가 발생했어요!",
            style = HapHapTheme.typography.subtitle.b24,
            color = HapHapTheme.colors.gray800,
        )

        Spacer(modifier = Modifier.height(24.dp))

        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_alert_53),
            contentDescription = null,
            tint = HapHapTheme.colors.subred,
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "일시적인 오류가 발생했어요\n잠시 후 다시 시도해주세요",
            style = HapHapTheme.typography.caption.sb12,
            color = HapHapTheme.colors.gray400,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.weight(363f))
    }
}

@Preview(showBackground = true)
@Composable
private fun HapHapErrorViewPreview() {
    HapHapTheme {
        HapHapErrorView(onBackClick = {})
    }
}