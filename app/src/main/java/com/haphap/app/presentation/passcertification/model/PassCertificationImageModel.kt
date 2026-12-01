package com.haphap.app.presentation.passcertification.model

data class PassCertificationImageModel(
    val uri: String,
    val isError: Boolean = false,
    val imageId: Long? = null,
)
