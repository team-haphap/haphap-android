package com.haphap.app.presentation.passcertification.detail.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.haphap.app.R
import com.haphap.app.core.designsystem.component.image.UrlImage
import com.haphap.app.core.designsystem.theme.HapHapTheme
import com.haphap.app.core.extensions.dashedBorder
import com.haphap.app.core.extensions.noRippleClickable
import com.haphap.app.presentation.passcertification.model.PassCertificationImageModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
fun PassCertificationAddImageSection(
    images: ImmutableList<PassCertificationImageModel>,
    maxImageCount: Int,
    onAddImageClick: () -> Unit,
    onDeleteImageClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val validImageCount = images.count { !it.isError }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = "제출한 이미지",
                style = HapHapTheme.typography.body.sb16,
                color = HapHapTheme.colors.gray900,
            )

            Text(
                text = "$validImageCount/$maxImageCount",
                style = HapHapTheme.typography.body.b14,
                color = HapHapTheme.colors.gray600,
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            images.forEachIndexed { index, image ->
                PassCertificationAddedImage(
                    image = image,
                    onDeleteClick = { onDeleteImageClick(index) },
                    modifier = Modifier.weight(1f),
                )
            }

            if (images.size < maxImageCount) {
                PassCertificationAddImageButton(
                    onClick = onAddImageClick,
                    modifier = Modifier.weight(1f),
                )
            }

            repeat(maxImageCount - images.size - 1) {
                Spacer(modifier = Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "최대 ${maxImageCount}장, 이미지당 10MB까지 가능해요.\n반려된 이미지가 한달동안 수정되지 않으면 등록이 취소돼요.",
            style = HapHapTheme.typography.caption.m12,
            color = HapHapTheme.colors.gray300,
        )
    }
}

@Composable
private fun PassCertificationAddedImage(
    image: PassCertificationImageModel,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(6.dp)

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(shape = shape)
            .background(color = HapHapTheme.colors.white)
            .border(
                width = 1.dp,
                color = HapHapTheme.colors.gray200,
                shape = shape,
            ),
    ) {
        UrlImage(
            url = image.uri,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )

        if (image.isError) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = HapHapTheme.colors.bg50),
            )

            Icon(
                imageVector = ImageVector.vectorResource(id = R.drawable.ic_alert_red_48),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.align(Alignment.Center),
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(32.dp)
                .noRippleClickable(onClick = onDeleteClick),
            contentAlignment = Alignment.TopEnd,
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(id = R.drawable.ic_delete_circle_17),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.padding(top = 3.dp, end = 2.dp),
            )
        }
    }
}

@Composable
private fun PassCertificationAddImageButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .aspectRatio(1f)
            .clip(shape = RoundedCornerShape(6.dp))
            .background(color = HapHapTheme.colors.gray100)
            .dashedBorder(
                color = HapHapTheme.colors.gray200,
                cornerRadius = 6.dp,
                dashLength = 4.dp,
                gapLength = 4.dp,
            )
            .noRippleClickable(onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(
            space = 10.dp,
            alignment = Alignment.CenterVertically,
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.ic_register_add_image_42),
            contentDescription = null,
            tint = HapHapTheme.colors.gray600,
        )

        Text(
            text = "사진 추가",
            style = HapHapTheme.typography.caption.sb12,
            color = HapHapTheme.colors.gray600,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun PassCertificationAddImageSectionPreview() {
    HapHapTheme {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            PassCertificationAddImageSection(
                images = persistentListOf(),
                maxImageCount = 3,
                onAddImageClick = {},
                onDeleteImageClick = {},
            )

            PassCertificationAddImageSection(
                images = persistentListOf(
                    PassCertificationImageModel(uri = ""),
                    PassCertificationImageModel(uri = ""),
                ),
                maxImageCount = 3,
                onAddImageClick = {},
                onDeleteImageClick = {},
            )

            PassCertificationAddImageSection(
                images = persistentListOf(
                    PassCertificationImageModel(uri = "", isError = true),
                ),
                maxImageCount = 3,
                onAddImageClick = {},
                onDeleteImageClick = {},
            )
        }
    }
}
