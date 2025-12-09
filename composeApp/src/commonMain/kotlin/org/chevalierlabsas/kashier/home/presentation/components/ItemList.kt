package org.chevalierlabsas.kashier.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.chevalierlabsas.kashier.home.domain.Item

@Composable
fun ItemList(
    modifier: Modifier = Modifier,
    onEdit: () -> Unit,
    onAdd: () -> Unit,
    item: Item
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    ) {
        Row(
            modifier = Modifier
                .padding(start = 12.dp, top = 8.dp, end = 12.dp, bottom = 8.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically)
            ) {
                Text(
                    style = MaterialTheme.typography.bodySmall,
                    text = item.name,
                )
                Text(
                    text = "Rp. " + item.price.toInt().toString(),
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(Modifier.weight(1f))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
            ) {
                IconButton(
                    modifier = Modifier.size(16.dp),
                    onClick = { onEdit() },
                    content = {
                        Icon(
                            imageVector = Icons.Filled.Edit,
                            contentDescription = "edit barang"
                        )
                    }
                )
                IconButton(
                    modifier = Modifier.size(16.dp),
                    onClick = { onAdd() },
                    content = {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "add barang"
                        )
                    }
                )
            }
        }
    }
}