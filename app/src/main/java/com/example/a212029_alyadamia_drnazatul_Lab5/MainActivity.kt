package com.example.a212029_alyadamia_drnazatul_Lab5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212029_alyadamia_drnazatul_Lab5.ui.AddPeriodScreen
import com.example.a212029_alyadamia_drnazatul_Lab5.ui.CalendarScreen
import com.example.a212029_alyadamia_drnazatul_Lab5.ui.InsightsScreen
import com.example.a212029_alyadamia_drnazatul_Lab5.ui.MainScreen
import com.example.a212029_alyadamia_drnazatul_Lab5.ui.PeriodViewModel
import com.example.a212029_alyadamia_drnazatul_Lab5.ui.SymptomsScreen
import com.example.a212029_alyadamia_drnazatul_Lab5.ui.theme.AppTheme

enum class Screen {
    Home,
    AddPeriod,
    Calendar,
    Symptoms,
    Insight
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme(dynamicColor = false) {
                // Panggil PeriodApp tanpa parameter, dia akan guna default factory
                PeriodApp()
            }
        }
    }
}

@Composable
fun PeriodApp(
    // Kita pastikan ia guna AppViewModelProvider.Factory yang awak buat dkt bawah tu
    viewModel: PeriodViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.name
    ) {
        composable(route = Screen.Home.name) {
            MainScreen(
                onAddClick = { navController.navigate(Screen.AddPeriod.name) },
                onCalendarClick = { navController.navigate(Screen.Calendar.name) },
                onSymptomsClick = { navController.navigate(Screen.Symptoms.name) },
                onInsightsClick = { navController.navigate(Screen.Insight.name) },
                viewModel = viewModel
            )
        }

        composable(route = Screen.AddPeriod.name) {
            AddPeriodScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable(route = Screen.Calendar.name) {
            CalendarScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable(route = Screen.Symptoms.name) {
            SymptomsScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable(route = Screen.Insight.name) {
            InsightsScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
    }
}

// Helper untuk menyediakan ViewModel dengan Repository yang betul
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PeriodApplication)
            PeriodViewModel(application.container.periodRepository)
        }
    }
}

// NOTA: Preview biasanya akan ERROR jika ViewModel memerlukan Database.
// Untuk Lab ini, kita comment atau biarkan saja, tapi jangan panggil viewModel() kosong.