package com.haphap.app.presentation.register.component

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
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
import com.haphap.app.presentation.register.model.RegisterProofImageModel
import com.haphap.app.presentation.register.type.RegisterProofImageErrorType
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
fun RegisterUploadedImageRow(
    images: ImmutableList<RegisterProofImageModel>,
    modifier: Modifier = Modifier,
) {
    val spacing = if (images.size == 2) 12.dp else 8.dp

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(101.dp),
        horizontalArrangement = Arrangement.spacedBy(spacing),
    ) {
        images.forEach { image ->
            key(image.uri) {
                RegisterUploadedImage(
                    image = image,
                    isMessageVisible = images.size == 1,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
            }
        }
    }
}

@Composable
private fun RegisterUploadedImage(
    image: RegisterProofImageModel,
    isMessageVisible: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(shape = RoundedCornerShape(6.dp))
            .background(color = HapHapTheme.colors.gray100)
            .border(
                width = 1.dp,
                color = HapHapTheme.colors.gray200,
                shape = RoundedCornerShape(6.dp),
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (image.error != null) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(id = R.drawable.ic_alert_red_25),
                    contentDescription = null,
                    tint = Color.Unspecified,
                )

                if (isMessageVisible) {
                    Text(
                        text = "이미지를 불러오는데 실패했어요.",
                        style = HapHapTheme.typography.caption.m12,
                        color = HapHapTheme.colors.subred,
                    )
                }
            }
        } else {
            UrlImage(
                url = image.uri.toString(),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterUploadedImageRowPreview() {
    val success = RegisterProofImageModel(
        uri = Uri.parse("content://preview/1"),
        fileName = "",
        fileSize = "",
    )
    val failure = RegisterProofImageModel(
        uri = Uri.parse("content://preview/2"),
        fileName = "",
        fileSize = "",
        error = RegisterProofImageErrorType.LOAD_FAILED,
    )

    HapHapTheme {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            RegisterUploadedImageRow(images = persistentListOf(failure))

            RegisterUploadedImageRow(images = persistentListOf(success, failure))

            RegisterUploadedImageRow(
                images = persistentListOf(
                    success,
                    success.copy(uri = Uri.parse("content://preview/3")),
                    failure,
                ),
            )
        }
    }
}
