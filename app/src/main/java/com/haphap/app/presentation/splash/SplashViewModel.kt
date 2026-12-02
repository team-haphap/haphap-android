package com.haphap.app.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.haphap.app.core.util.suspendRunCatching
import com.haphap.app.data.local.datasource.api.LocalTokenDataSource
import com.haphap.app.data.repository.api.passcard.PassCardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val localTokenDataSource: LocalTokenDataSource,
    private val passCardRepository: PassCardRepository,
) : ViewModel() {
    private val _isLoggedIn = MutableStateFlow<Boolean?>(null)
    val isLoggedIn: StateFlow<Boolean?> = _isLoggedIn

    private val _recentUnconfirmedPassCardId = MutableStateFlow<Int?>(null)
    val recentUnconfirmedPassCardId: StateFlow<Int?> = _recentUnconfirmedPassCardId

    private val _hasUnconfirmedPassCard = MutableStateFlow(false)
    val hasUnconfirmedPassCard: StateFlow<Boolean> = _hasUnconfirmedPassCard

    init {
        checkLoginState()
    }

    private fun checkLoginState() {
        viewModelScope.launch {
            val loginCheck = async {
                val accessToken = suspendRunCatching { localTokenDataSource.getAccessToken() }.getOrNull()
                val isLoggedIn = !accessToken.isNullOrBlank()
                if (isLoggedIn) fetchUnconfirmedPassCards()
                isLoggedIn
            }
            delay(MIN_SPLASH_DELAY_MS)

            _isLoggedIn.value = loginCheck.await()
        }
    }

    private suspend fun fetchUnconfirmedPassCards() {
        passCardRepository.getUnconfirmedPassCards()
            .onSuccess { model ->
                _recentUnconfirmedPassCardId.value = model.id
                _hasUnconfirmedPassCard.value = model.hasExpiredUnconfirmedCards
            }
            .onFailure { error ->
                Timber.e("$error 미확인 합격카드 조회에 실패했습니다")
            }
    }

    companion object {
        private const val MIN_SPLASH_DELAY_MS = 2000L
    }
}