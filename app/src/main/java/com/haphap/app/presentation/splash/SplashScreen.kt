package com.haphap.app.presentation.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImagePainter.State.Empty.painter
import com.haphap.app.R
import com.haphap.app.core.designsystem.theme.HapHapTheme

@Composable
fun SplashRoute(
    isFromPush: Boolean,
    navigateToHome: () -> Unit,
    navigateToLogin: () -> Unit,
    navigateToPassCardDetail: (Int) -> Unit,
    navigateToPassCardStorage: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SplashViewModel = hiltViewModel(),
) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsStateWithLifecycle()

    LaunchedEffect(isLoggedIn) {
        when (isLoggedIn) {
            true -> {
                val passCardId = viewModel.recentUnconfirmedPassCardId.value
                when {
                    isFromPush -> navigateToHome()
                    passCardId != null -> navigateToPassCardDetail(passCardId)
                    viewModel.hasUnconfirmedPassCard.value -> navigateToPassCardStorage()
                    else -> navigateToHome()
                }
            }

            false -> navigateToLogin()
            null -> Unit
        }
    }

    SplashScreen(modifier = modifier)
}

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(HapHapTheme.colors.white)
            .padding(bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.weight(258f))

        Image(
            painter = painterResource(R.drawable.img_logo_symbol),
            contentDescription = null,
            modifier = Modifier.size(122.dp),
        )

        Spacer(modifier = Modifier.weight(265f))

        Image(
            painter = painterResource(R.drawable.img_logo_wordmark),
            contentDescription = null,
            modifier = Modifier.size(width = 144.dp, height = 22.dp),
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "합격 발표가 움직이는 순간",
            style = HapHapTheme.typography.body.r14,
            color = HapHapTheme.colors.gray400,
        )
    }
}

@Preview
@Composable
private fun SplashScreenPreview() {
    HapHapTheme {
        SplashScreen()
    }
}
