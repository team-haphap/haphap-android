package com.haphap.app.presentation.common.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.chip.FilterChipContent
import com.haphap.app.core.designsystem.component.chip.HapHapFilterChip
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.presentation.common.model.ChipListModel
import com.haphap.app.presentation.common.state.CategoryChipState
import kotlinx.collections.immutable.ImmutableList

@Composable
fun HapHapCategoryChipList(
    chipList: ImmutableList<ChipListModel>,
    selectedChips: ImmutableList<String>,
    onFilterClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onIconFilterClick: () -> Unit = {},
    appliedFilterCount: Int? = null,
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 20.dp, top = 4.dp, end = 20.dp, bottom = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Box {
                HapHapFilterChip(
                    content = FilterChipContent.IconContent(
                        iconRes = R.drawable.ic_filter_20,
                        iconContentDescription = "직군 필터",
                    ),
                    onFilterClick = onIconFilterClick,
                    isFilterSelected = false,
                )

                if (appliedFilterCount != null) {
                    FilterCountBadge(
                        count = appliedFilterCount,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 4.dp, y = (-4).dp),
                    )
                }
            }
        }

        items(
            items = chipList,
            key = { it.id },
        ) {
            HapHapFilterChip(
                content = FilterChipContent.TextContent(it.category),
                onFilterClick = { onFilterClick(it.category) },
                isFilterSelected = selectedChips.contains(it.category),
            )
        }
    }
}

@Composable
private fun FilterCountBadge(
    count: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(16.dp)
            .background(color = HapHapTheme.colors.gray500, shape = CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = count.toString(),
            style = HapHapTheme.typography.caption.sb10.copy(
                fontWeight = FontWeight.Bold,
                lineHeight = 12.sp,
            ),
            color = HapHapTheme.colors.white,
        )
    }
}

@Preview
@Composable
private fun HapHapCategoryChipListPreview() {
    HapHapTheme {
        var categoryChipState by remember { mutableStateOf(CategoryChipState()) }

        HapHapCategoryChipList(
            chipList = categoryChipState.chipList,
            selectedChips = categoryChipState.selectedChips,
            onFilterClick = { category ->
                categoryChipState = categoryChipState.toggle(category)
            },
            appliedFilterCount = categoryChipState.appliedFilterCount,
        )
    }
}
