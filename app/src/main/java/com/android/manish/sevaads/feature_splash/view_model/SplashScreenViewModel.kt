package com.android.manish.sevaads.feature_splash.view_model

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject


sealed class SplashScreenUIState {
    object Empty : SplashScreenUIState()
    data class Error(val message: String) : SplashScreenUIState()
}

@HiltViewModel
class SplashScreenViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<SplashScreenUIState>(SplashScreenUIState.Empty)
    val uiState: StateFlow<SplashScreenUIState> = _uiState.asStateFlow()

    fun showPermissionNotGrantedMessage() {
        _uiState.value =
            SplashScreenUIState.Error("Camera permission not granted. Ellu Ads require access to camera to function properly. Please grant camera permission from the app settings")
    }

}