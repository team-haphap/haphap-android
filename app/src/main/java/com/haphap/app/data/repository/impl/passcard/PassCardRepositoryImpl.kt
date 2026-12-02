package com.haphap.app.data.repository.impl.passcard

import com.haphap.app.core.util.suspendRunCatching
import com.haphap.app.data.mapper.passcard.toModel
import com.haphap.app.data.model.passcard.PassCardDetailModel
import com.haphap.app.data.model.passcard.PassCardStorageModel
import com.haphap.app.data.model.passcard.PassCardUnconfirmedModel
import com.haphap.app.data.remote.datasource.api.passcard.PassCardDataSource
import com.haphap.app.data.remote.dto.checkData
import com.haphap.app.data.repository.api.passcard.PassCardRepository
import jakarta.inject.Inject
import retrofit2.HttpException

class PassCardRepositoryImpl @Inject constructor(
    private val passCardDataSource: PassCardDataSource,
) : PassCardRepository {
    override suspend fun getPassCardStorage(): Result<List<PassCardStorageModel>> =
        suspendRunCatching {
            passCardDataSource.getPassCardStorage()
                .checkData()
                .cards
                .map { it.toModel() }
        }

    override suspend fun getPassCardDetail(registrationId: Int): Result<PassCardDetailModel> =
        suspendRunCatching {
            passCardDataSource.getPassCardDetail(registrationId)
                .checkData()
                .toModel()
        }

    override suspend fun getUnconfirmedPassCards(): Result<List<PassCardUnconfirmedModel>> =
        suspendRunCatching {
            passCardDataSource.getUnconfirmedPassCards()
                .checkData()
                .passCards
                .map { it.toModel() }
        }

    override suspend fun patchPassCardConfirm(registrationId: Int): Result<Unit> =
        suspendRunCatching {
            val response = passCardDataSource.patchPassCardConfirm(registrationId)

            if (!response.isSuccessful) throw HttpException(response)
        }
}