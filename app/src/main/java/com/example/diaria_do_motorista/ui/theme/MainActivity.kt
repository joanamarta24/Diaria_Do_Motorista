package com.example.diaria_do_motorista.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.diaria_do_motorista.HomeScreen
import com.example.diaria_do_motorista.ui.theme.feature.feature.login.LoginScreen
import com.itextpdf.kernel.pdf.PdfName.Screen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Diaria_Do_MotoristaTheme {
                val dirkTheme = isSystemInDarkTheme()
                Diaria_Do_MotoristaTheme(
                    darkTheme = isDarkTheme
                ) {
                    val navController = rememberNavController()
                    if (isUserLoggedIn()) {
                        Screen.Home.route
                    } else {
                        Screen.Login.route
                    }
                }
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = startDestination
                    ) {
                        // Tela de Splash
                        composable(Screen.Splash.route) {
                            AppSplashScreen(
                                onTimeout = {
                                    navController.navigate(
                                        if (isUserLoggedIn()) {
                                            Screen.Home.route
                                        } else {
                                            Screen.Login.route
                                        }
                                    ) {
                                        popUpTo(Screen.Splash.route) { inclusive = true }
                                    }
                                }
                            )
                        }
                        //TELA DE LOGIN
                        composable(Screen.Login.route) {
                            LoginScreen(
                                onLoginSuccess = {
                                    navController.navigate(Screen.Home.route) {
                                        popUpTo(Screen.Login.route) { inclusive = true }
                                    }
                                },
                                onNavigateToRegister = {
                                    // Navegar para tela de registro
                                },
                                onNavigateToForgotPassword = {
                                    // Navegar para tela de recuperação de senha
                                }
                            )
                        }
                     //TELA HOME(PRINCIPAL)
                        composable(Screen.Home.route) {
                            HomeScreen(
                                onLogout = {
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(Screen.Home.route) { inclusive = true }
                                    }
                                },
                                onNavigateToDiarias ={
                                    //Navegar para tela de diárias
                                },
                                onNavigateToVeiculos = {
                                    //Navegar para tela de veículos
                                },
                                onNavigateToTransportadoras = {
                                    //Navegar para tela de transportadoras
                                }
                            )
                        }

                    }
                }
            }
        }
    }
}
//Funçao para verificar se o usuário está logado
private fun isUserLoggedIn(): Boolean {
    // Implementar verificação com SecurePreferences
    // return securePreferences.getCredentials() != null
    return true //Temporário
}
//Função para limpar sessão do usuário
private fun clearUserSession() {
    // Implementar limpeza de sessão
    // securePreferences.clearCredentials()
}
//====SEALED CLASS PARA ROTAS ====
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Home : Screen("home")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object Diarias : Screen("diarias")
    object Veiculos : Screen("veiculos")
    object Transportadoras : Screen("transportadoras")
    object Perfil : Screen("perfil")
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
        style = MaterialTheme.typography.headlineMedium
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Diaria_Do_MotoristaTheme {
        Greeting("Android")
    }
}