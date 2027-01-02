package com.haphap.app.presentation.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.haphap.app.core.designsystem.component.empty.HapHapIconEmpty
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.PresentChanceType
import com.haphap.app.data.model.calendar.CalendarPostingModel
import com.haphap.app.presentation.calendar.CalendarContract.SideEffect.NavigateToJobDetail
import com.haphap.app.presentation.calendar.component.CalendarListCardComponent
import com.haphap.app.presentation.calendar.component.HapHapCustomCalendar
import kotlinx.collections.immutable.persistentListOf
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun CalendarRoute(
    navigateToJobDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CalendarViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.sideEffect.collect { sideEffect ->
                when (sideEffect) {
                    is NavigateToJobDetail -> navigateToJobDetail(sideEffect.postingId)
                }
            }
        }
    }

    CalendarScreen(
        uiState = uiState,
        onCalendarDateClick = viewModel::updateSelectedDate,
        onCalendarCardClick = viewModel::onCalendarCardClick,
        onCalendarMonthChange = viewModel::calendar,
        modifier = modifier,
    )
}

@Composable
private fun CalendarScreen(
    uiState: CalendarContract.State,
    onCalendarDateClick: (LocalDate) -> Unit,
    onCalendarCardClick: (Int) -> Unit,
    onCalendarMonthChange: (YearMonth) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
    ) {
        HapHapCustomCalendar(
            selectedDate = uiState.selectedDate,
            calendarByMonth = uiState.calendarByMonth,
            onClick = onCalendarDateClick,
            onMonthChange = onCalendarMonthChange,
        )

        HorizontalDivider(
            thickness = 10.dp,
            color = HapHapTheme.colors.gray100
        )

        uiState.selectedDate?.let { date ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = HapHapTheme.colors.white)
                    .padding(start = 20.dp, top = 20.dp, end = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = "${date.monthValue}월 ${date.dayOfMonth}일 발표 예상",
                    style = HapHapTheme.typography.body.sb16,
                    color = HapHapTheme.colors.gray700,
                )

                Text(
                    text = uiState.calendarCardList.size.toString(),
                    style = HapHapTheme.typography.body.sb16,
                    color = HapHapTheme.colors.primary500,
                )
            }
        }

        if (uiState.calendarCardList.isEmpty()) {
            HapHapIconEmpty(
                text = "발표 예상 공고가 없습니다",
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = HapHapTheme.colors.white),
            )
        } else {
            val listState = rememberSaveable(
                uiState.selectedDate,
                saver = LazyListState.Saver
            ) { LazyListState() }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = HapHapTheme.colors.white)
                    .padding(horizontal = 20.dp),
                state = listState,
                contentPadding = PaddingValues(top = 8.dp, bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(
                    items = uiState.calendarCardList,
                    key = { it.id },
                ) { card ->
                    CalendarListCardComponent(
                        title = card.title,
                        stage = card.stageName,
                        imageUrl = card.logoImageUrl,
                        //Todo: 서버 구현 후 실제 데이터로 수정
                        companyName = "카카오",
                        category = "개발/데이터",
                        onClick = { onCalendarCardClick(card.id) }
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun CalendarScreenPreview() {
    HapHapTheme {
        CalendarScreen(
            uiState = CalendarContract.State(
                selectedDate = LocalDate.now(),
                calendarCardList = persistentListOf(
                    CalendarPostingModel(
                        id = 1,
                        title = "2026 신입 개발자 공개채용",
                        stageName = "서류",
                        likelihood = PresentChanceType.NONE,
                        participantCount = 32,
                        logoImageUrl = "",
                    ),
                    CalendarPostingModel(
                        id = 2,
                        title = "2026 신입 개발자 공개채용",
                        stageName = "서류",
                        likelihood = PresentChanceType.NONE,
                        participantCount = 32,
                        logoImageUrl = "",
                    ),
                    CalendarPostingModel(
                        id = 3,
                        title = "2026 신입 개발자 공개채용",
                        stageName = "서류",
                        likelihood = PresentChanceType.NONE,
                        participantCount = 32,
                        logoImageUrl = "",
                    ),
                    CalendarPostingModel(
                        id = 4,
                        title = "2026 신입 개발자 공개채용",
                        stageName = "서류",
                        likelihood = PresentChanceType.NONE,
                        participantCount = 32,
                        logoImageUrl = "",
                    ),
                    CalendarPostingModel(
                        id = 5,
                        title = "2026 신입 개발자 공개채용",
                        stageName = "서류",
                        likelihood = PresentChanceType.NONE,
                        participantCount = 32,
                        logoImageUrl = "",
                    ),
                ),
            ),
            onCalendarDateClick = {},
            onCalendarCardClick = {},
            onCalendarMonthChange = {},
        )
    }
}
