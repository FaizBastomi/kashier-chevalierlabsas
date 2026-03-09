package org.chevalierlabsas.kashier.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TextSnippet
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kashier.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemBottomSheet(
    itemId: Int?,
    itemName: String,
    onItemNameChange: (String) -> Unit,
    itemPrice: String,
    onItemPriceChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onDismissRequest: () -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        content = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 32.dp, top = 8.dp)
            ) {
                Text(
                    text = if (itemId != null) {
                        stringResource(Res.string.bottom_sheet_edit_title)
                    } else stringResource(Res.string.bottom_sheet_add_title),
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(Res.string.bottom_sheet_field_name),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = itemName,
                    onValueChange = onItemNameChange,
                    placeholder = { Text(stringResource(Res.string.bottom_sheet_field_name)) },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TextSnippet,
                            contentDescription = stringResource(Res.string.bottom_sheet_field_name)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        focusedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        focusedLeadingIconColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        focusedPlaceholderColor = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(Res.string.bottom_sheet_field_price),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = itemPrice,
                    onValueChange = onItemPriceChange,
                    placeholder = { Text(stringResource(Res.string.bottom_sheet_field_price_hint)) },
                    prefix = {
                        Text(
                            text = stringResource(Res.string.bottom_sheet_field_rupiah_prefix),
                            fontWeight = FontWeight.Bold
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        focusedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        focusedLeadingIconColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        focusedPlaceholderColor = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                )
                SaveButton(
                    modifier = Modifier.fillMaxWidth(),
                    onSave = onSubmit
                )
            }
        }
    )
}