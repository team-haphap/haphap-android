package com.haphap.app.presentation.mypage.profile

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.haphap.app.core.designsystem.component.button.HapHapBasicButton
import com.haphap.app.core.designsystem.component.toast.LocalToastTrigger
import com.haphap.app.core.designsystem.component.topbar.HapHapTopBar
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.ButtonSize
import com.haphap.app.core.designsystem.type.ButtonType
import com.haphap.app.core.extensions.noRippleClickable
import com.haphap.app.core.extensions.toastBottomInset
import com.haphap.app.presentation.mypage.profile.component.ProfileImageSection
import com.haphap.app.presentation.mypage.profile.component.ProfileTextFieldSection
import com.haphap.app.presentation.mypage.profile.ProfileContract.SideEffect.NavigateBack
import com.haphap.app.presentation.mypage.profile.ProfileContract.SideEffect.OpenImagePicker
import com.haphap.app.presentation.mypage.profile.ProfileContract.SideEffect.ShowToast

@Composable
fun ProfileRoute(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    val showToast = LocalToastTrigger.current

    val imagePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> uri?.let(viewModel::onImageSelected) }

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.sideEffect.collect { sideEffect ->
                when (sideEffect) {
                    is NavigateBack -> navigateBack()

                    is OpenImagePicker -> imagePicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )

                    is ShowToast -> showToast(sideEffect.msg, false)
                }
            }
        }
    }

    ProfileScreen(
        uiState = uiState,
        nicknameState = viewModel.nicknameState,
        nicknameInputTransformation = viewModel.nicknameInputTransformation,
        onBackClick = viewModel::onBackClick,
        onImageClick = viewModel::onImageClick,
        onSaveClick = viewModel::onSaveClick,
        modifier = modifier,
    )
}

@Composable
private fun ProfileScreen(
    uiState: ProfileContract.State,
    nicknameState: TextFieldState,
    nicknameInputTransformation: InputTransformation,
    onBackClick: () -> Unit,
    onImageClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .noRippleClickable(onClick = { focusManager.clearFocus() }),
        containerColor = HapHapTheme.colors.white,
        topBar = {
            HapHapTopBar(
                title = "프로필 수정",
                onBackClick = onBackClick,
                modifier = Modifier.padding(horizontal = 20.dp),
            )
        },
        bottomBar = {
            HapHapBasicButton(
                text = "저장하기",
                size = ButtonSize.Large,
                colorType = ButtonType.Primary(enabled = uiState.isSaveEnabled),
                onClick = onSaveClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .imePadding()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .toastBottomInset(),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            ProfileImageSection(
                imageUrl = uiState.profileImageUrl,
                onImageClick = onImageClick,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 49.dp),
            )

            Spacer(modifier = Modifier.height(12.dp))

            ProfileTextFieldSection(
                state = nicknameState,
                text = "닉네임",
                nicknameStatus = uiState.nicknameStatus,
                inputTransformation = nicknameInputTransformation,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    HapHapTheme {
        ProfileScreen(
            uiState = ProfileContract.State(),
            nicknameState = rememberTextFieldState("죠르디"),
            nicknameInputTransformation = {},
            onBackClick = {},
            onImageClick = {},
            onSaveClick = {},
        )
    }
}
