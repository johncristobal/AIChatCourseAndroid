package mx.cristobal.aichatcourseapp.services.avatar.models

import android.os.Parcelable
import com.google.firebase.firestore.Exclude
import com.google.firebase.firestore.PropertyName
import kotlinx.parcelize.Parcelize
import java.util.Date

@Parcelize
data class AvatarModel(
    @get:PropertyName("avatar_id")
    @field:PropertyName("avatar_id")
    val avatarId: String = "",

    val name: String? = null,
    @get:PropertyName("character_action")
    @field:PropertyName("character_action")
    val characterActionRaw: String? = null,

    @get:PropertyName("character_location")
    @field:PropertyName("character_location")
    val characterLocationRaw : String? = null,

    @get:PropertyName("character_option")
    @field:PropertyName("character_option")
    val characterOptionRaw : String? = null,

    @get:PropertyName("profile_image_name")
    @field:PropertyName("profile_image_name")
    val profileImageName: String? = null,

    @get:PropertyName("author_id")
    @field:PropertyName("author_id")
    val authorId : String? = null,
    @get:PropertyName("date_created")
    @field:PropertyName("date_created")
    val dateCreated : Date? = null,
    @get:PropertyName("click_count")
    @field:PropertyName("click_count")
    val clickCount : Int? = null
) : Parcelable {

    @get:Exclude
    val characterAction: CharacterAction?
        get() = CharacterAction.from(characterActionRaw)

    @get:Exclude
    val characterLocation: CharacterLocation?
        get() = CharacterLocation.from(characterLocationRaw)

    @get:Exclude
    val characterOption: CharacterOption?
        get() = CharacterOption.from(characterOptionRaw)

    companion object {

        val mocks = listOf(
            AvatarModel(
                avatarId = "avatar_1",
                name = "Alpha",
                characterOptionRaw = CharacterOption.MAN.name,
                characterActionRaw = CharacterAction.SMILING.name,
                characterLocationRaw = CharacterLocation.PARK.name,
                profileImageName = "https://picsum.photos/id/1011/600/600",
                authorId = "author_1",
                dateCreated = Date(),
                clickCount = 42
            ),
            AvatarModel(
                avatarId = "avatar_2",
                name = "Beta",
                characterOptionRaw = CharacterOption.MAN.name,
                characterActionRaw = CharacterAction.STUDYING.name,
                characterLocationRaw = CharacterLocation.MUSEUM.name,
                profileImageName = "https://picsum.photos/id/1027/600/600",
                authorId = "author_2",
                dateCreated = Date(),
                clickCount = 128
            ),
            AvatarModel(
                avatarId = "avatar_3",
                name = "Gamma",
                characterOptionRaw = CharacterOption.ALIEN.name,
                characterActionRaw = CharacterAction.WORKING.name,
                characterLocationRaw = CharacterLocation.SPACE.name,
                profileImageName = "https://picsum.photos/id/1069/600/600",
                authorId = "author_3",
                dateCreated = Date(),
                clickCount = 256
            ),
            AvatarModel(
                avatarId = "avatar_4",
                name = "Delta",
                characterOptionRaw = CharacterOption.DOG.name,
                characterActionRaw = CharacterAction.WALKING.name,
                characterLocationRaw = CharacterLocation.FOREST.name,
                profileImageName = "https://picsum.photos/id/237/600/600",
                authorId = "author_1",
                dateCreated = Date(),
                clickCount = 15
            ),
            AvatarModel(
                avatarId = "avatar_5",
                name = "Epsilon",
                characterOptionRaw = CharacterOption.CAT.name,
                characterActionRaw = CharacterAction.RELAXING.name,
                characterLocationRaw = CharacterLocation.CITY.name,
                profileImageName = "https://picsum.photos/id/1025/600/600",
                authorId = "author_4",
                dateCreated = Date(),
                clickCount = 99
            )
        )

        val mock = mocks.first()
    }

    fun description(): String {
        return "A ${this.characterOption?.plural()} that is ${this.characterAction?.name?.lowercase()} in the ${this.characterLocation?.name?.lowercase()}"
    }
}

enum class CharacterOption {
    MAN, WOMAN, ALIEN, DOG, CAT;

    var plural: () -> String = {
        when (this) {
            MAN -> "men"
            WOMAN -> "women"
            ALIEN -> "aliens"
            DOG -> "dogs"
            CAT -> "cats"
        }
    }

    companion object {
        fun from(value: String?): CharacterOption? {
            return entries.firstOrNull { it.name.equals(value, ignoreCase = true) }
        }
    }
}

enum class CharacterAction {
    SMILING, SITTING, EATING, DRINKING, WALKING, SHOPPING, STUDYING, WORKING, RELAXING, FIGHTING, CRYING, SLEEPING;

    companion object {
        fun from(value: String?): CharacterAction? {
            return entries.firstOrNull { it.name.equals(value, ignoreCase = true) }
        }
    }
}

enum class CharacterLocation {
    PARK, MALL, MUSEUM, CITY, FOREST, SPACE;

    companion object {
        fun from(value: String?): CharacterLocation? {
            return entries.firstOrNull { it.name.equals(value, ignoreCase = true) }
        }
    }
}