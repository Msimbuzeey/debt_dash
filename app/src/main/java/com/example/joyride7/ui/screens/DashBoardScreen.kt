package com.example.joyride7.ui.screens

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.joyride7.AboutDestination
import com.example.joyride7.di.AppViewModelProvider
import com.example.joyride7.DashBoard
import com.example.joyride7.MainViewModel
import com.example.joyride7.R
import com.example.joyride7.SettingsDestination
import com.example.joyride7.ui.components.DashCard
import com.example.joyride7.ui.components.NavItem
import com.example.joyride7.ui.components.NewUserDialog
import com.example.joyride7.ui.components.UserCard
import kotlinx.coroutines.launch

val navItems = listOf(
    NavItem("Home", DashBoard, R.drawable.ic_outline_home),
    NavItem("Settings", SettingsDestination, R.drawable.ic_outline_settings),
    NavItem("About", AboutDestination, R.drawable.ic_outline_info)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashBoardScreen(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel = viewModel(factory = AppViewModelProvider.Factory),
    onUserCLick: (Int) -> Unit,
    onNavigate: (Any) -> Unit
) {
    val homeUiState by mainViewModel.homeUiState.collectAsStateWithLifecycle()

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    /*val totalDebit = remember { Animatable(0f) }
    val totalCredit = remember { Animatable(0f) }

    LaunchedEffect(homeUiState.totalDebted) {
        totalDebit.animateTo(homeUiState.totalDebted.toFloat(), animationSpec = tween(3000))
    }
    LaunchedEffect(homeUiState.totalCredited) {
        totalCredit.animateTo(homeUiState.totalCredited.toFloat(), animationSpec = tween(3000))
    }*/

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                navItems.forEach { navItem ->
                    NavigationDrawerItem(
                        label = { Text(text = navItem.label) },
                        selected = false,
                        onClick = { onNavigate(navItem.route) },
                        icon = {
                            Icon(
                                painter = painterResource(id = navItem.inactiveIcon),
                                contentDescription = null
                            )
                        },
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text(text = "Dashboard") },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                coroutineScope.launch {
                                    drawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            }) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_menu),
                                contentDescription = "navigation icon"
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search User Entry"
                            )
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { mainViewModel.toggleDialogVisibility(true) }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_add),
                        contentDescription = "Add Creditor/Debtor"
                    )
                }
            }
        ) { paddingValues ->
            Column(modifier = modifier.padding(paddingValues)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DashCard(
                        value = homeUiState.totalDebted,
                    )
                    DashCard(
                        value = homeUiState.totalCredited,
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { /*TODO*/ }) {
                        Text(text = "Date added", Modifier.padding(horizontal = 6.dp))
                        Icon(
                            painter = painterResource(id = R.drawable.ic_sort),
                            contentDescription = "Sort Users"
                        )
                    }
                }
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    contentPadding = PaddingValues(horizontal = 2.dp)
                ) {
                    items(homeUiState.userList, key = { it.id }) { user ->
                        Box {
                            var isMenuExpanded by remember {
                                mutableStateOf(false)
                            }
                            UserCard(
                                user = user,
                                dateDue = "20 December 2025",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .combinedClickable(
                                        onLongClick = { isMenuExpanded = true },
                                        onClick = { onUserCLick(user.id) })
                                    .padding(horizontal = 8.dp),
                            )
                            DropdownMenu(
                                expanded = isMenuExpanded,
                                onDismissRequest = { isMenuExpanded = false }
                            ) {
                                DropdownMenuItem(
                                    onClick = {},
                                    text = { Text("Resolve") },
                                    leadingIcon = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_handshake),
                                            contentDescription = null
                                        )
                                    })
                                DropdownMenuItem(
                                    onClick = { mainViewModel.deleteUser(user.id) },
                                    text = { Text("Delete") },
                                    leadingIcon = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_delete_outline),
                                            contentDescription = null
                                        )
                                    })
                            }
                        }
                    }
                }
            }
            if (mainViewModel.isNewUserDialogOpen) {
                NewUserDialog(
                    onSaveClicked = {
                        mainViewModel.saveNewUser(it)
                        mainViewModel.toggleDialogVisibility(false)
                    },
                    toggleIsVisible = { mainViewModel.toggleDialogVisibility(mode = it) })
            }
        }
    }
}