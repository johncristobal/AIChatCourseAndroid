package mx.cristobal.aichatcourseapp.services.avatar.services.remote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import mx.cristobal.aichatcourseapp.services.avatar.models.AvatarModel
import javax.inject.Inject

data class ExploreUIState(
    val isLoading: Boolean = false,
    val featuredAvatars: List<AvatarModel> = emptyList(),
    val popularAvatars: List<AvatarModel> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class AvatarViewModel @Inject constructor(
    private val avatarRepository: AvatarRepository
) : ViewModel() {

    private val _avatars = MutableStateFlow<List<AvatarModel>>(emptyList())
    val avatars: StateFlow<List<AvatarModel>> = _avatars.asStateFlow()

    private val _avatarsForAuthor = MutableStateFlow<List<AvatarModel>>(emptyList())
    val avatarsForAuthor: StateFlow<List<AvatarModel>> = _avatarsForAuthor.asStateFlow()

    private val _uiState = MutableStateFlow(ExploreUIState())
    val uiState: StateFlow<ExploreUIState> = _uiState.asStateFlow()

    init {
        _uiState.update {
            it.copy(
                isLoading = true,
                error = null
            )
        }

        getFeaturedAvatars()
        getPopularAvatars()
    }

    fun getAvatar(avatarId: String): AvatarModel {
        return AvatarModel.mocks.first { it.avatarId == avatarId }
    }

    fun getPopularAvatars() {
        viewModelScope.launch {
            try {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        popularAvatars = avatarRepository.getPopularAvatars()
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }

    fun getAvatarsForAuthor(authorId: String) {
        _avatarsForAuthor.value = AvatarModel.mocks
    }

    fun getFeaturedAvatars() {
        viewModelScope.launch {
            try {
                _uiState.update {
                    it.copy(
                        featuredAvatars = avatarRepository.getFeaturedAvatars()
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }
}