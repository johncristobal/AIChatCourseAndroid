package mx.cristobal.aichatcourseapp.services.auth

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import mx.cristobal.aichatcourseapp.services.user.services.AuthRepository

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    val auth = authRepository.currentUser
}
