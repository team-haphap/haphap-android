package com.haphap.app.presentation.passcard.storage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.haphap.app.core.designsystem.component.circular_progress_indicator.HapHapPullToRefreshBox
import com.haphap.app.core.designsystem.component.empty.HapHapRegisterEmpty
import com.haphap.app.core.designsystem.component.topbar.HapHapTopBar
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.data.model.passcard.PassCardStorageModel
import com.haphap.app.presentation.passcard.storage.PassCardStorageContract.SideEffect.NavigateBack
import com.haphap.app.presentation.passcard.storage.PassCardStorageContract.SideEffect.NavigateToPassCardDetail
import com.haphap.app.presentation.passcard.storage.PassCardStorageContract.SideEffect.NavigateToRegister
import com.haphap.app.presentation.passcard.storage.component.PassCardStorageItem
import kotlinx.collections.immutable.persistentListOf

@Composable
fun PassCardStorageRoute(
    navigateBack: () -> Unit,
    navigateToRegister: () -> Unit,
    navigateToPassCardDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PassCardStorageViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.sideEffect.collect { sideEffect ->
                when (sideEffect) {
                    is NavigateBack -> navigateBack()
                    is NavigateToRegister -> navigateToRegister()
                    is NavigateToPassCardDetail -> navigateToPassCardDetail(sideEffect.id)
                }
            }
        }
    }

    PassCardStorageScreen(
        uiState = uiState,
        onBackClick = viewModel::onBackClick,
        onRegisterClick = viewModel::onRegisterClick,
        onPassCardClick = viewModel::onPassCardClick,
        onRefresh = viewModel::onRefresh,
        modifier = modifier,
    )
}

@Composable
fun PassCardStorageScreen(
    uiState: PassCardStorageContract.State,
    onBackClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onPassCardClick: (Int) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = HapHapTheme.colors.white,
        topBar = {
            HapHapTopBar(
                title = "합격카드 보관함",
                onBackClick = onBackClick,
                modifier = Modifier.padding(horizontal = 20.dp),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
        ) {
            Text(
                text = "합격카드를 모았어요. 언제든 꺼내볼 수 있어요.",
                style = HapHapTheme.typography.body.sb13,
                color = HapHapTheme.colors.gray400,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            HapHapPullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            ) {
                if (uiState.isLoaded && uiState.passCardStorageList.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                    ) {
                        Spacer(modifier = Modifier.weight(227f))

                        HapHapRegisterEmpty(
                            title = "등록된 합격이 없어요.",
                            description = "탭에서 합격 결과를 공유해보세요!",
                            onRegisterClick = onRegisterClick,
                        )

                        Spacer(modifier = Modifier.weight(345f))
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        items(
                            items = uiState.passCardStorageList,
                            key = { it.id }
                        ) {
                            PassCardStorageItem(
                                imageUrl = it.imageUrl,
                                companyName = it.companyName,
                                category = it.category,
                                title = it.title,
                                onItemClick = { onPassCardClick(it.id) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PassCardStorageScreenPreview() {
    HapHapTheme {
        PassCardStorageScreen(
            uiState = PassCardStorageContract.State(
                passCardStorageList = persistentListOf(
                    PassCardStorageModel(
                        id = 1,
                        imageUrl = "",
                        companyName = "카카오",
                        category = "개발/데이터",
                        title = "AI 서비스 기획",
                    ),
                    PassCardStorageModel(
                        id = 2,
                        imageUrl = "",
                        companyName = "카카오",
                        category = "개발/데이터",
                        title = "AI 서비스 기획",
                    ),
                ),
            ),
            onBackClick = {},
            onRegisterClick = {},
            onPassCardClick = {},
            onRefresh = {},
        )
    }
}