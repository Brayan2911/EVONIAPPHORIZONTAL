package com.app.evoniapp

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.app.evoniapp.navigation.Route
import com.app.evoniapp.ui.screens.*

@Composable
fun EvoniNavHost(
    navController: NavHostController,
    paddingValues: PaddingValues,
    onToggleTheme: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Route.Splash.route,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable(Route.Splash.route) {
            SplashScreen(onFinished = { navController.navigate(Route.Login.route) { popUpTo(Route.Splash.route) { inclusive = true } } })
        }
        composable(Route.Login.route) {
            LoginScreen(
                onLogin = { navController.navigate(Route.Home.route) { popUpTo(Route.Login.route) { inclusive = true } } },
                onRegister = { navController.navigate(Route.Register.route) }
            )
        }
        composable(Route.Register.route) {
            RegisterScreen(
                onRegistered = { navController.navigate(Route.Home.route) { popUpTo(Route.Register.route) { inclusive = true } } },
                onNavigateBackToLogin = { navController.popBackStack() }
            )
        }

        // --- FLUJO PRINCIPAL ---
        composable(Route.Home.route) {
            HomeScreen(
                onOpenProfile = { navController.navigate(Route.Profile.route) },
                onOpenAccount = { navController.navigate(Route.Settings.route) },
                onOpenTasks = { navController.navigate(Route.Tasks.route) },
                onOpenGuests = { navController.navigate(Route.Guests.route) },
                onOpenBudget = { navController.navigate(Route.Budget.route) },
                onOpenEvents = { navController.navigate(Route.Events.route) },
                onToggleTheme = onToggleTheme
            )
        }
        composable(Route.Profile.route) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onEdit = { navController.navigate(Route.EditProfile.route) },
                onOpenAccount = { navController.navigate(Route.Settings.route) },
                onOpenEvents = { navController.navigate(Route.Events.route) }
            )
        }

        composable(Route.Events.route) {
            EventsScreen(navController)
        }

        composable(Route.AddEvent.route) {
            AddEventScreen(navController)
        }

        composable(Route.EditProfile.route) {
            EditProfileScreen(
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }
        composable(Route.Settings.route) {
            AccountConfigScreen(
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }

        composable(Route.Tasks.route) {
            TasksScreen(navController)
        }

        composable(Route.AddTask.route) {
            AddTaskScreen(navController)
        }

        // --- SECCIÓN DE PRESUPUESTO (CORREGIDA Y COMPLETA) ---

        // 1. Ruta para la lista de presupuestos
        composable(Route.Budget.route) {
            BudgetScreen(navController)
        }

        // 2. Ruta para añadir un nuevo presupuesto
        composable(Route.AddBudget.route) {
            AddBudgetScreen(navController)
        }

        // 3. Ruta para ver el detalle de un presupuesto
        composable(
            route = "budget_detail/{eventName}",
            arguments = listOf(navArgument("eventName") { type = NavType.StringType })
        ) { backStackEntry ->
            BudgetDetailScreen(
                navController = navController,
                eventName = backStackEntry.arguments?.getString("eventName")
            )
        }

        // 4. Ruta para editar un presupuesto existente
        composable(
            route = "edit_budget/{eventName}",
            arguments = listOf(navArgument("eventName") { type = NavType.StringType })
        ) { backStackEntry ->
            val eventName = backStackEntry.arguments?.getString("eventName")
            EditBudgetScreen(
                navController = navController,
                eventName = eventName
            )
        }

        // --- SECCIÓN DE INVITADOS ---
        composable(Route.Guests.route) {
            GuestsScreen(
                onBackPressed = { navController.popBackStack() },
                onAddGuestPressed = { navController.navigate(Route.AddGuest.route) },
                onGuestCardClick = { eventName ->
                    navController.navigate("event_guest_list/$eventName")
                }
            )
        }

        composable(
            route = Route.EventGuestList.route,
            arguments = listOf(navArgument("eventName") { type = NavType.StringType })
        ) {
            val eventName = it.arguments?.getString("eventName") ?: ""
            EventGuestListScreen(
                eventName = eventName,
                onBackPressed = { navController.popBackStack() },
                onAddGuestPressed = { navController.navigate(Route.AddGuest.route) },
                onEditGuestPressed = { guestId ->
                    navController.navigate("edit_guest/$guestId")
                }
            )
        }

        composable(Route.AddGuest.route) {
            AddGuestScreen(
                onBackPressed = { navController.popBackStack() },
                onSave = { navController.popBackStack() } // Navigate back on save
            )
        }

        composable(
            route = Route.EditGuest.route,
            arguments = listOf(navArgument("guestId") { type = NavType.IntType })
        ) {
            val guestId = it.arguments?.getInt("guestId") ?: 0
            EditGuestScreen(
                guestId = guestId,
                onBackPressed = { navController.popBackStack() },
                onSave = { navController.popBackStack() } // Navigate back on save
            )
        }
    }
}