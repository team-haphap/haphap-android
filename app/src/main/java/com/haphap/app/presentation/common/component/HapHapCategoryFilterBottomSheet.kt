package com.haphap.app.presentation.common.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.button.HapHapBasicButton
import com.haphap.app.core.designsystem.component.chip.FilterChipContent
import com.haphap.app.core.designsystem.component.chip.HapHapFilterChip
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.ButtonSize
import com.haphap.app.core.designsystem.type.ButtonType
import com.haphap.app.core.extensions.noRippleClickable
import com.haphap.app.presentation.common.state.CategoryChipState
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.launch

/**
 * 직군 필터 바텀시트입니다.
 *
 * 시트 안에서 고른 값은 [적용하기]를 눌렀을 때만 [onApplyClick]으로 전달되고,
 * 닫기 버튼 / 바깥 영역 탭 / 아래로 끌어내리기로 닫으면 버려집니다.
 * 화면 회전 등 구성 변경 시에는 시트에서 고르던 값이 유지됩니다.
 *
 * @param appliedChipState 현재 화면에 적용되어 있는 칩 상태. 시트를 열 때 이 값으로 시작합니다.
 * @param onDismissRequest 적용 없이 시트가 닫힐 때 호출되는 콜백
 * @param onApplyClick [적용하기] 클릭 시, 시트에서 고른 칩 상태와 함께 호출되는 콜백
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HapHapCategoryFilterBottomSheet(
    appliedChipState: CategoryChipState,
    onDismissRequest: () -> Unit,
    onApplyClick: (CategoryChipState) -> Unit,
    modifier: Modifier = Modifier,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val coroutineScope = rememberCoroutineScope()
    var draftSelectedChips by rememberSaveable { mutableStateOf(appliedChipState.selectedChips.toList()) }
    val draftChipState = appliedChipState.copy(selectedChips = draftSelectedChips.toPersistentList())

    val hideAndThen: (() -> Unit) -> Unit = { action ->
        coroutineScope.launch { sheetState.hide() }.invokeOnCompletion {
            if (!sheetState.isVisible) action()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        containerColor = HapHapTheme.colors.white,
        scrimColor = HapHapTheme.colors.bg50,
        dragHandle = { FilterBottomSheetGrabber() },
    ) {
        CategoryFilterBottomSheetContent(
            chipState = draftChipState,
            onChipClick = { draftSelectedChips = draftChipState.toggle(it).selectedChips.toList() },
            onCloseClick = { hideAndThen(onDismissRequest) },
            onResetClick = { draftSelectedChips = draftChipState.reset().selectedChips.toList() },
            onApplyClick = { hideAndThen { onApplyClick(draftChipState) } },
        )
    }
}

@Composable
private fun FilterBottomSheetGrabber() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(width = 36.dp, height = 4.dp)
                .background(
                    color = HapHapTheme.colors.gray200,
                    shape = RoundedCornerShape(2.dp),
                ),
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CategoryFilterBottomSheetContent(
    chipState: CategoryChipState,
    onChipClick: (String) -> Unit,
    onCloseClick: () -> Unit,
    onResetClick: () -> Unit,
    onApplyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val applyButtonText = if (chipState.isAllSelected) {
        "적용하기"
    } else {
        "${chipState.selectedChips.size}개 적용하기"
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "직군 선택",
                    style = HapHapTheme.typography.subtitle.b20,
                    color = HapHapTheme.colors.gray700,
                    modifier = Modifier.weight(1f),
                )

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_close_24),
                    contentDescription = "닫기",
                    tint = HapHapTheme.colors.gray600,
                    modifier = Modifier
                        .size(24.dp)
                        .noRippleClickable(onClick = onCloseClick),
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "관심 직군의 공고만 모아볼 수 있어요",
                    style = HapHapTheme.typography.body.m14,
                    color = HapHapTheme.colors.gray500,
                )

                Text(
                    text = "중복 선택",
                    style = HapHapTheme.typography.caption.b12.copy(fontSize = 11.sp, lineHeight = 16.sp),
                    color = HapHapTheme.colors.primary500,
                    modifier = Modifier
                        .background(
                            color = HapHapTheme.colors.sub100,
                            shape = RoundedCornerShape(4.dp),
                        )
                        .padding(horizontal = 6.dp, vertical = 1.dp),
                )
            }
        }

        FlowRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            chipState.chipList.forEach { chip ->
                HapHapFilterChip(
                    content = FilterChipContent.TextContent(chip.category),
                    onFilterClick = { onChipClick(chip.category) },
                    isFilterSelected = chip.category in chipState.selectedChips,
                )
            }
        }

        HorizontalDivider(
            thickness = 1.dp,
            color = HapHapTheme.colors.gray100,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 4.dp),
        ) {
            HapHapBasicButton(
                text = "초기화",
                size = ButtonSize.Medium,
                colorType = ButtonType.Gray,
                onClick = onResetClick,
                modifier = Modifier.width(104.dp),
            )

            Spacer(modifier = Modifier.width(12.dp))

            HapHapBasicButton(
                text = applyButtonText,
                size = ButtonSize.Medium,
                colorType = ButtonType.Primary(enabled = true),
                onClick = onApplyClick,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CategoryFilterBottomSheetContentPreview() {
    HapHapTheme {
        CategoryFilterBottomSheetContent(
            chipState = CategoryChipState().toggle("기획").toggle("디자인"),
            onChipClick = {},
            onCloseClick = {},
            onResetClick = {},
            onApplyClick = {},
        )
    }
}
