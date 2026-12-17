package id.antasari.p06.wargahub.navigation

import androidx.compose.runtime.*
import id.antasari.p06.wargahub.ui.auth.LoginScreen
import id.antasari.p06.wargahub.ui.auth.RegisterScreen
import id.antasari.p06.wargahub.ui.home.HomeScreen
import id.antasari.p06.wargahub.ui.profile.ProfileScreen
import id.antasari.p06.wargahub.ui.settings.SettingsScreen

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf("login") }

    when (currentScreen) {
        "login" -> LoginScreen(
            onLoginClick = {
                currentScreen = "home"
            },
            onRegisterClick = {
                currentScreen = "register"
            }
        )

        "register" -> RegisterScreen(
            onRegisterClick = {
                currentScreen = "login"
            },
            onLoginClick = {
                currentScreen = "login"
            }
        )

        "home" -> HomeScreen()

        "profile" -> ProfileScreen()

        "settings" -> SettingsScreen()
    }
}