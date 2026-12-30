package com.example.a211176_adamaiman_drnorizal_project1

import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a211176_adamaiman_drnorizal_project1.data.TransactionType
import com.example.a211176_adamaiman_drnorizal_project1.ui.DashboardScreen
import com.example.a211176_adamaiman_drnorizal_project1.ui.FinanceViewModel
import com.example.a211176_adamaiman_drnorizal_project1.ui.GigDetailScreen
import com.example.a211176_adamaiman_drnorizal_project1.ui.GigScreen
import com.example.a211176_adamaiman_drnorizal_project1.ui.HistoryScreen
import com.example.a211176_adamaiman_drnorizal_project1.ui.SavingScreen
import com.example.a211176_adamaiman_drnorizal_project1.ui.TransactionScreen

enum class FinanceScreen(val title: String) {
    Dashboard("Dashboard"),
    Saving("Saving"),
    Transaction("transaction"),
    History("history"),
    Gigs("gigs"),
    GigsDetail("detail")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinanceAppBar(
    currentScreen: FinanceScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(currentScreen.title) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back)
                    )
                }
            }
        }
    )
}

@Composable
fun FinanceApp(
    viewModel: FinanceViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = FinanceScreen.valueOf(
        backStackEntry?.destination?.route ?: FinanceScreen.Dashboard.name
    )

    Scaffold(
        topBar = {
            FinanceAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        val uiState by viewModel.uiState.collectAsState()
        val totalMoney = uiState.balance

        NavHost(
            navController = navController,
            startDestination = FinanceScreen.Dashboard.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(FinanceScreen.Dashboard.name) {
                DashboardScreen(
                    totalMoney = totalMoney,
                    onSavingClick = { navController.navigate(FinanceScreen.Saving.name) },
                    onTransactionClick = {
                        viewModel.clearPendingTransfer()
                        navController.navigate(FinanceScreen.Transaction.name)
                    },
                    onGigsClick = { navController.navigate(FinanceScreen.Gigs.name) },
                    onHistoryClick = { navController.navigate(FinanceScreen.History.name) }
                )
            }
            composable(FinanceScreen.Saving.name) {
                val bankName = "Maybank"
                SavingScreen(
                    totalMoney = totalMoney,
                    bankName = bankName,
                    onConfirm = { amount ->
                        viewModel.setPendingTransfer(amount, bankName)
                        navController.navigate(FinanceScreen.Transaction.name)
                    }
                )
            }
            composable(FinanceScreen.Transaction.name) {
                TransactionScreen(
                    presetAmount = uiState.pendingAmount.ifEmpty { null },
                    presetDestination = uiState.pendingDestination.ifEmpty { null },
                    onConfirm = { destination, amount ->
                        viewModel.addTransaction(
                            type = TransactionType.EXPENSE,
                            category = "Transfer",
                            amount = amount,
                            note = "To $destination"
                        )
                        viewModel.clearPendingTransfer()
                        navController.popBackStack(FinanceScreen.Dashboard.name, inclusive = false)
                    }
                )
            }
            composable(FinanceScreen.History.name) {
                HistoryScreen()
            }
            composable(FinanceScreen.Gigs.name) {
                GigScreen(
                    myGigs = uiState.myGigs,
                    availableGigs = uiState.availableGigs,
                    onGigClick = { gig ->
                        viewModel.selectGig(gig)
                        navController.navigate(FinanceScreen.GigsDetail.name)
                    }
                )
            }
            composable(FinanceScreen.GigsDetail.name) {
                uiState.selectedGig?.let { gig ->
                    GigDetailScreen(
                        gig = gig,
                        isRequested = gig.id in uiState.requestedGigIds,
                        onSubmit = {
                            viewModel.requestGig(gig)
                            navController.popBackStack()
                        },
                        onComplete = {
                            viewModel.completeGig(gig)
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}