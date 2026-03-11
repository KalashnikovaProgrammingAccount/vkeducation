package com.example.vkeducation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vkeducation.ui.theme.VkeducationTheme

class MainActivity : ComponentActivity() {

    private val apps = listOf(
        App(1, "СберБанк Онлайн – с Салютом", "Больше чем банк", "Финансы", Icons.Default.AccountBalance),
        App(2, "Яндекс.Браузер — с Алисой", "Быстрый и безопасный браузер", "Инструменты", Icons.Default.Language),
        App(3, "Почта Mail.ru", "Почтовый клиент для любых ящиков", "Инструменты", Icons.Default.Email),
        App(4, "Яндекс Навигатор", "Парковки и заправки – по пути", "Транспорт", Icons.Default.Map),
        App(5, "Мой МТС", "Мой МТС — центр экосистемы МТС", "Инструменты", Icons.Default.Phone),
        App(6, "Яндекс — с Алисой", "Яндекс — поиск всегда под рукой", "Инструменты", Icons.Default.Search)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VkeducationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(apps = apps)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(apps: List<App>) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "app_list"
    ) {
        composable("app_list") {
            AppListScreen(
                apps = apps,
                onAppClick = { app ->
                    navController.navigate("app_card/${app.id}")
                }
            )
        }

        composable("app_card/{appId}") { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId")?.toInt()
            val app = apps.find { it.id == appId }
            if (app != null) {
                AppCardScreen(app = app)
            }
        }
    }
}