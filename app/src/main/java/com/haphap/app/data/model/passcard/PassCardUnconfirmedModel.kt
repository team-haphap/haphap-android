package com.haphap.app.data.model.passcard

import java.time.LocalDateTime

data class PassCardUnconfirmedModel(
    val id: Int,
    val userName: String,
    val companyName: String,
    val recruitName: String,
    val logoUrl: String,
    val backgroundImageUrl: String,
    val approvedAt: LocalDateTime,
)