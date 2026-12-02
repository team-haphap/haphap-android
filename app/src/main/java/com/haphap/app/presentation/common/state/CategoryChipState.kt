package com.haphap.app.presentation.common.state

import androidx.compose.runtime.Immutable
import com.haphap.app.presentation.common.model.ChipListModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class CategoryChipState(
    val chipList: ImmutableList<ChipListModel> = DEFAULT_CHIP_LIST,
    val selectedChips: PersistentList<String> = persistentListOf(ALL_CATEGORY),
) {
    val queryCategoryList: List<String>?
        get() = selectedChips.takeUnless { it.isAllSelected() }

    val isAllSelected: Boolean
        get() = selectedChips.isAllSelected()

    val appliedFilterCount: Int?
        get() = selectedChips.size.takeUnless { isAllSelected }

    val orderedSelectedChips: List<String>
        get() = chipList.map { it.category }.filter { it in selectedChips }

    val appliedToastMessage: String
        get() {
            val chips = orderedSelectedChips
            return when {
                isAllSelected -> "모든 직군의 공고를 볼 수 있어요."
                chips.size <= 2 -> "${chips.joinToString(", ")} 직군의 공고를 볼 수 있어요."
                else -> "선택한 ${chips.size}개 직군의 공고를 볼 수 있어요."
            }
        }

    fun toggle(category: String): CategoryChipState =
        copy(
            selectedChips = when {
                category == ALL_CATEGORY -> persistentListOf(ALL_CATEGORY)
                selectedChips.size == 1 && selectedChips.contains(category) -> persistentListOf(ALL_CATEGORY)
                selectedChips.contains(category) -> selectedChips.remove(category)
                else -> selectedChips.remove(ALL_CATEGORY).add(category)
            }
        )

    fun hasSameSelection(other: CategoryChipState): Boolean =
        selectedChips.toSet() == other.selectedChips.toSet()

    fun reset(): CategoryChipState = copy(selectedChips = persistentListOf(ALL_CATEGORY))

    companion object {
        const val ALL_CATEGORY = "전체"

        private fun List<String>.isAllSelected(): Boolean = singleOrNull() == ALL_CATEGORY

        val DEFAULT_CHIP_LIST: ImmutableList<ChipListModel> = persistentListOf(
            ChipListModel(id = 1, category = ALL_CATEGORY),
            ChipListModel(id = 2, category = "기획"),
            ChipListModel(id = 3, category = "디자인"),
            ChipListModel(id = 4, category = "인사"),
            ChipListModel(id = 5, category = "영업"),
            ChipListModel(id = 6, category = "개발/데이터"),
            ChipListModel(id = 7, category = "금융/보험"),
        )
    }
}
