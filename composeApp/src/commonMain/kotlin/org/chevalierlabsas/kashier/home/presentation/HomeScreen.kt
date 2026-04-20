package org.chevalierlabsas.kashier.home.presentation

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kashier.composeapp.generated.resources.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.chevalierlabsas.kashier.core.navigation.HistoryDestination
import org.chevalierlabsas.kashier.home.presentation.components.*
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit,
    onNavigate: (Any) -> Unit
) {

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.userName) {
        delay(500)
        if (state.userName.isBlank()) {
            onEvent(HomeEvent.CreateUserName)
        } else {
            scope.launch {
                snackbarHostState.showSnackbar(
                    message = "Username telah dibuat: " + state.userName
                )
            }
        }
    }
    LaunchedEffect(state.items) {
        if (state.items.isEmpty()) {
            onEvent(HomeEvent.OnLoadData)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(Res.string.app_name))
                },
                actions = {
                    IconButton(
                        onClick = { onNavigate(HistoryDestination) }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.History,
                            contentDescription = stringResource(Res.string.history_topbar)
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    onEvent(HomeEvent.OnShowBottomSheet(true))
                },
                containerColor = MaterialTheme.colorScheme.tertiary,
                text = { Text(text = stringResource(Res.string.add_item_fab_label)) },
                icon = { Icon(Icons.Filled.Add, contentDescription = stringResource((Res.string.add_item_fab_label))) }
            )
        }
    ) { paddingValues ->
        if (state.showBottomSheet) {
            ItemBottomSheet(
                itemId = state.itemId,
                itemName = state.itemName,
                itemPrice = state.itemPrice,
                onItemNameChange = {},
                onItemPriceChange = {},
                onSubmit = {},
                onDismissRequest = { onEvent(HomeEvent.OnShowBottomSheet(false)) }
            )
        }
        LazyColumn(
            contentPadding = paddingValues,
        ) {
            item {
                TotalPriceHeader(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    totalPrice = state.totalPrice
                )
            }
            item {
                SaveButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    onSave = { TODO("Save data.") },
                )
            }
            item {
                CustomDivider(
                    modifier = Modifier.padding(start = 16.dp, end = 4.dp),
                    label = stringResource(Res.string.selected_item_label),
                    visible = state.showSelectedItem,
                    onAction = { visible ->
                        onEvent(HomeEvent.OnSelectedItemVisibilityChange(visible))
                    }
                )
            }
            item {
                AnimatedVisibility(
                    visible = state.showSelectedItem,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    FlowRow(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        content = {
                            if (state.selectedItems.isEmpty()) {
                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    text = stringResource(Res.string.selected_no_item),
                                    style = MaterialTheme.typography.titleMedium,
                                    textAlign = TextAlign.Center
                                )
                            } else {
                                state.selectedItems.map { item ->
                                    SelectedItemChip(
                                        onRemove = {
                                            onEvent(HomeEvent.OnRemoveItem(item))
                                        },
                                        item = item,
                                        modifier = Modifier.padding(horizontal = 4.dp),
                                    )
                                }
                            }
                        }
                    )
                }
            }
            item {
                CustomDivider(
                    modifier = Modifier.padding(start = 16.dp, end = 4.dp),
                    label = stringResource(Res.string.all_item_label),
                    visible = state.showAllItem,
                    onAction = { visible ->
                        onEvent(HomeEvent.OnAllItemVisibilityChange(visible))
                    }
                )
            }
            item {
                AnimatedVisibility(
                    visible = state.showAllItem,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    SearchBar(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        query = state.searchQuery,
                        onQueryChange = { query ->
                            onEvent(HomeEvent.OnSearchQueryChange(query))
                        },
                    )
                }
            }
            items(state.items) { item ->
                AnimatedVisibility(
                    visible = state.showAllItem,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    ItemList(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                        item = item,
                        onEdit = { },
                        onAdd = {
                            onEvent(HomeEvent.OnAddItem(item))
                        }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        state = HomeState(),
        onEvent = {},
        onNavigate = {}
    )
}