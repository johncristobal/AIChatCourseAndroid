package mx.cristobal.aichatcourseapp.services.avatar.services.remote

import android.content.Context
import android.graphics.Bitmap
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.SetOptions
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.tasks.await
import mx.cristobal.aichatcourseapp.services.avatar.models.AvatarModel
import mx.cristobal.aichatcourseapp.services.avatar.models.CharacterOption
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AvatarRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val collection: CollectionReference
        get() = FirebaseFirestore.getInstance().collection("avatars")

    suspend fun createAvatar(avatar: AvatarModel, image: Bitmap) {
        val path = "avatars/${avatar.avatarId}"
        // TODO: Replace with your actual FirebaseImageUploadService implementation
        // val url = FirebaseImageUploadService().uploadImage(image, path)
        val imageUrl = ""

        val updatedAvatar = avatar.copy(profileImageName = imageUrl)
        collection.document(updatedAvatar.avatarId).set(updatedAvatar, SetOptions.merge()).await()
    }

    suspend fun getFeaturedAvatars(): List<AvatarModel> {
//        throw Exception("Unable to fetch featured avatars from server.")
        val snapshot = collection.limit(50).get().await()
        val avatars = snapshot.toObjects(AvatarModel::class.java)
        return avatars.shuffled().take(5)
    }

    suspend fun getPopularAvatars(): List<AvatarModel> {
        val snapshot = collection
            .orderBy("click_count", Query.Direction.DESCENDING)
            .limit(200)
            .get()
            .await()
        return snapshot.toObjects(AvatarModel::class.java)
    }

    suspend fun getAvatarsForCategory(category: CharacterOption): List<AvatarModel> {
        val snapshot = collection
            .whereEqualTo("character_option", category.name)
            .limit(200)
            .get()
            .await()
        return snapshot.toObjects(AvatarModel::class.java)
    }

    suspend fun getAvatarsForAuthor(userId: String): List<AvatarModel> {
        val snapshot = collection
            .whereEqualTo("author_id", userId)
            .orderBy("date_created", Query.Direction.DESCENDING)
            .get()
            .await()
        return snapshot.toObjects(AvatarModel::class.java)
    }

    suspend fun getAvatar(id: String): AvatarModel? {
        val document = collection.document(id).get().await()
        return document.toObject(AvatarModel::class.java)
    }

    suspend fun removeAuthorIdFromAvatar(avatarId: String) {
        collection.document(avatarId)
            .update("author_id", FieldValue.delete())
            .await()
    }

    suspend fun removeAuthorIdFromAllUsersAvatars(id: String) {
        val avatars = getAvatarsForAuthor(id)
        coroutineScope {
            avatars.map { avatar ->
                async {
                    removeAuthorIdFromAvatar(avatar.avatarId)
                }
            }.awaitAll()
        }
    }

    suspend fun incrementAvatarCount(id: String) {
        collection.document(id)
            .update("click_count", FieldValue.increment(1))
            .await()
    }
}
