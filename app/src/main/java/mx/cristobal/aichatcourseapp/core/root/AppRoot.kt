package mx.cristobal.aichatcourseapp.core.root

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.serialization.Serializable
import mx.cristobal.aichatcourseapp.core.onboarding.OnboardingRoot
import mx.cristobal.aichatcourseapp.core.tabbar.MainView
import mx.cristobal.aichatcourseapp.core.welcome.WelcomeScreen
import mx.cristobal.aichatcourseapp.services.auth.AuthViewModel


@Serializable
sealed interface AppRoute: NavKey {

    @Serializable
    data object Welcome : AppRoute, NavKey

    @Serializable
    data object Onboarding : AppRoute, NavKey

    @Serializable
    data object Home : AppRoute, NavKey

}

@Composable
fun AppRoot(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val currentUser by authViewModel.auth.collectAsStateWithLifecycle()

    // Detect if there's an active user and if they are signed in with Google
    val isUserSignedIn = currentUser != null
    val isGoogleSignedIn = remember(currentUser) {
        currentUser?.providerData?.any { it.providerId == GoogleAuthProvider.PROVIDER_ID } == true
    }

    val backStack = rememberNavBackStack(
        if (isUserSignedIn) AppRoute.Home else AppRoute.Welcome
    )

    // Automatically react to sign-in / sign-out state changes
    LaunchedEffect(isUserSignedIn) {
        if (isUserSignedIn) {
            if (!backStack.contains(AppRoute.Home)) {
                backStack.clear()
                backStack.add(AppRoute.Home)
            }
        } else {
            if (!backStack.contains(AppRoute.Welcome)) {
                backStack.clear()
                backStack.add(AppRoute.Welcome)
            }
        }
    }

    NavDisplay(
        modifier = modifier.fillMaxSize(),
        backStack = backStack,
        entryProvider = entryProvider {
            entry<AppRoute.Welcome> {
                WelcomeScreen(
                    onContinue = { backStack.add(AppRoute.Onboarding) }
                )
            }
            entry<AppRoute.Onboarding> {
                OnboardingRoot(
                    onFinish = { backStack.add(AppRoute.Home) }
                )
            }
            entry<AppRoute.Home> {
                MainView()
            }
        }
    )
}