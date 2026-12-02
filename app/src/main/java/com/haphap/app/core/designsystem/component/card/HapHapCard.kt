package com.haphap.app.core.designsystem.component.card


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.core.designsystem.component.chip.HapHapDeadlineChip
import com.haphap.app.core.designsystem.component.chip.HapHapInfoChip
import com.haphap.app.core.designsystem.component.chip.HapHapStatusChip
import com.haphap.app.core.designsystem.component.image.UrlImage
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.designsystem.type.CardType
import com.haphap.app.core.designsystem.type.InfoChipType
import com.haphap.app.core.designsystem.type.StatusChipType
import com.haphap.app.core.extensions.noRippleClickable

/**
 * 공고 카드 공통 컴포넌트입니다.
 * BIG/SMALL 타입에 따라 이미지 비율, 카드 크기, 텍스트 스타일이 변경됩니다.
 *
 * @param type 카드 타입 (BIG, SMALL)
 * @param imageUrl 카드 이미지 URL
 * @param category 직무 카테고리 (예: 개발/데이터)
 * @param stage 전형명 (예: 서류, 최종)
 * @param dDay 발표까지 남은 일수
 * @param company 회사명
 * @param description 기업 설명
 * @param onCardClick 카드 클릭 시 동작
 */

@Composable
fun HapHapCard(
    type: CardType,
    imageUrl: String,
    category: String,
    stage: String,
    dDay: String,
    company: String,
    description: String,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .noRippleClickable(onClick = onCardClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(type.imageRatio)
                .clip(shape = RoundedCornerShape(4.dp)),
        ) {
            UrlImage(
                url = imageUrl,
                contentScale = ContentScale.Crop,
                contentDescription = company,
                modifier = Modifier.fillMaxSize(),
            )

            if (category.isNotBlank()) {
                HapHapStatusChip(
                    text = category,
                    type = StatusChipType.CATEGORY,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 4.dp, bottom = 7.dp),
                )
            }
        }

        Column(
            modifier = Modifier.padding(top = 6.dp)
        ) {
            if (stage.isBlank()) {
                HapHapInfoChip(
                    chipText = "마감",
                    type = InfoChipType.CLOSED_DARKNESS,
                )
            } else {
                HapHapDeadlineChip(
                    stage = stage,
                    dDay = dDay,
                )
            }

            Spacer(modifier = Modifier.height(2.dp))

            Column(
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text(
                    text = company,
                    style = HapHapTheme.typography.body.sb14,
                    color = HapHapTheme.colors.gray700,
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = description,
                    style = HapHapTheme.typography.caption.sb12,
                    color = HapHapTheme.colors.gray500,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(end = 28.dp),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HapHapCardPreview() {
    HapHapTheme {
        Row(
            modifier = Modifier.padding(all = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            HapHapCard(
                type = CardType.BIG,
                imageUrl = "",
                category = "개발/데이터",
                stage = "",
                dDay = "D-2",
                company = "카카오",
                description = "공고명공고명공고명공고명공고명공고명공고명공고명",
                onCardClick = {},
                modifier = Modifier.width(155.dp),
            )

            HapHapCard(
                type = CardType.BIG,
                imageUrl = "",
                category = "개발/데이터",
                stage = "1차 전형",
                dDay = "D-2",
                company = "카카오",
                description = "공고명공고명공고명공고명공고명공고명공고명공고명",
                onCardClick = {},
                modifier = Modifier.width(155.dp),
            )
        }
    }
}
