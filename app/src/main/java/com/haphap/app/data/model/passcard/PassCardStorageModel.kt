package com.haphap.app.data.model.passcard

import java.time.LocalDateTime

data class PassCardStorageModel (
    val id: Int,
    val imageUrl: String,
    val companyName: String,
    val category: String,
    val title: String,
    val approvedAt: LocalDateTime,
)