package com.haphap.app.presentation.joblist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells.Fixed
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.haphap.app.core.designsystem.component.card.HapHapCard
import com.haphap.app.core.designsystem.component.circular_progress_indicator.HapHapPullToRefreshBox
import com.haphap.app.core.designsystem.component.searchbar.HapHapSearchBar
import com.haphap.app.core.designsystem.component.skeleton.HapHapSkeletonSearchBar
import com.haphap.app.core.designsystem.component.toast.LocalToastTrigger
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.CardType
import com.haphap.app.data.model.list.JobItemModel
import com.haphap.app.presentation.common.component.HapHapCategoryChipList
import com.haphap.app.presentation.common.component.HapHapCategoryChipListSkeleton
import com.haphap.app.presentation.common.component.HapHapCategoryFilterBottomSheet
import com.haphap.app.presentation.joblist.component.IconEmptyComponent
import com.haphap.app.presentation.joblist.component.skeleton.JobListGridSkeleton
import kotlinx.collections.immutable.persistentListOf

private val jobListChipSkeletonWidths = persistentListOf(36.dp, 41.dp, 41.dp, 41.dp, 41.dp, 41.dp, 41.dp, 41.dp, 41.dp)

@Composable
fun JobListRoute(
    navigateToSearch: () -> Unit,
    navigateToJobDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: JobListViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val gridState = rememberLazyGridState()
    val lifecycleOwner = LocalLifecycleOwner.current
    val showToast = LocalToastTrigger.current

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.sideEffect.collect { sideEffect ->
                when (sideEffect) {
                    is JobListContract.SideEffect.ShowToast -> showToast(sideEffect.message, false)
                }
            }
        }
    }

    LaunchedEffect(
        uiState.categoryChipState.selectedChips
    ) {
        gridState.scrollToItem(0)
    }

    JobListScreen(
        uiState = uiState,
        gridState = gridState,
        onSearchBarClick = navigateToSearch,
        onFilterClick = { viewModel.updateSelectedChips(it) },
        onFilterIconClick = viewModel::showFilterBottomSheet,
        onCardClick = { navigateToJobDetail(it) },
        onRefresh = viewModel::onRefresh,
        modifier = modifier,
    )

    if (uiState.isFilterBottomSheetVisible) {
        HapHapCategoryFilterBottomSheet(
            appliedChipState = uiState.categoryChipState,
            onDismissRequest = viewModel::dismissFilterBottomSheet,
            onApplyClick = viewModel::applyFilter,
        )
    }
}

@Composable
private fun JobListScreen(
    uiState: JobListContract.State,
    gridState: LazyGridState,
    onSearchBarClick: () -> Unit,
    onFilterClick: (String) -> Unit,
    onFilterIconClick: () -> Unit,
    onCardClick: (Int) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(color = HapHapTheme.colors.white)
            .padding(top = 10.dp),
    ) {
        if (uiState.isInitialLoading) {
            HapHapSkeletonSearchBar(
                modifier = Modifier.padding(horizontal = 20.dp),
            )
        } else {
            HapHapSearchBar(
                placeholder = "공고명을 검색해보세요!",
                onSearchBarClick = onSearchBarClick,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        HapHapPullToRefreshBox(
            isRefreshing = uiState.isRefreshing,
            onRefresh = onRefresh,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                if (uiState.isInitialLoading) {
                    HapHapCategoryChipListSkeleton(
                        chipWidths = jobListChipSkeletonWidths,
                    )
                } else {
                    HapHapCategoryChipList(
                        chipList = uiState.categoryChipState.chipList,
                        selectedChips = uiState.categoryChipState.selectedChips,
                        onFilterClick = onFilterClick,
                        onIconFilterClick = onFilterIconClick,
                        appliedFilterCount = uiState.categoryChipState.appliedFilterCount,
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                when (uiState.jobListUiState) {
                    JobListUiState.Idle, JobListUiState.Loading -> {
                        JobListGridSkeleton(
                            modifier = Modifier.padding(horizontal = 20.dp),
                        )
                    }

                    JobListUiState.Success -> {
                        LazyVerticalGrid(
                            columns = Fixed(2),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 20.dp),
                            state = gridState,
                            contentPadding = PaddingValues(bottom = 74.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            items(
                                items = uiState.jobList,
                                key = { it.id }
                            ) {
                                HapHapCard(
                                    type = CardType.SMALL,
                                    imageUrl = it.imageUrl,
                                    category = it.category,
                                    stage = it.stage,
                                    dDay = it.dDay,
                                    company = it.title,
                                    description = it.content,
                                    onCardClick = { onCardClick(it.id) },
                                )
                            }
                        }
                    }

                    JobListUiState.Empty -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState()),
                        ) {
                            IconEmptyComponent(
                                text = "해당 카테고리에 등록된 공고가 없습니다",
                                modifier = Modifier.padding(top = 190.dp),
                            )
                        }
                    }

                    is JobListUiState.Failure -> {}
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun JobListScreenPreview() {
    HapHapTheme {
        JobListScreen(
            uiState = JobListContract.State(
                jobList = persistentListOf(
                    JobItemModel(
                        id = 1,
                        imageUrl = "",
                        category = "개발",
                        stage = "서류",
                        dDay = "D-2",
                        title = "카카오",
                        content = "공고 설명",
                    ),
                    JobItemModel(
                        id = 2,
                        imageUrl = "",
                        category = "개발",
                        stage = "서류",
                        dDay = "D-2",
                        title = "카카오",
                        content = "공고 설명",
                    ),
                    JobItemModel(
                        id = 3,
                        imageUrl = "",
                        category = "개발",
                        stage = "서류",
                        dDay = "D-2",
                        title = "카카오",
                        content = "공고 설명",
                    ),
                    JobItemModel(
                        id = 4,
                        imageUrl = "",
                        category = "개발",
                        stage = "서류",
                        dDay = "D-2",
                        title = "카카오",
                        content = "공고 설명",
                    ),
                ),
                jobListUiState = JobListUiState.Success,
            ),
            gridState = rememberLazyGridState(),
            onSearchBarClick = {},
            onFilterClick = {},
            onFilterIconClick = {},
            onCardClick = {},
            onRefresh = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun JobListScreenInitialLoadingPreview() {
    HapHapTheme {
        JobListScreen(
            uiState = JobListContract.State(),
            gridState = rememberLazyGridState(),
            onSearchBarClick = {},
            onFilterClick = {},
            onFilterIconClick = {},
            onCardClick = {},
            onRefresh = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun JobListScreenFilterLoadingPreview() {
    HapHapTheme {
        JobListScreen(
            uiState = JobListContract.State(
                jobListUiState = JobListUiState.Loading,
                isInitialLoading = false,
            ),
            gridState = rememberLazyGridState(),
            onSearchBarClick = {},
            onFilterClick = {},
            onFilterIconClick = {},
            onCardClick = {},
            onRefresh = {},
        )
    }
}
