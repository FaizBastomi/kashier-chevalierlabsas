package org.chevalierlabsas.kashier.history.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDate
import org.chevalierlabsas.kashier.core.utils.formatCurrency
import org.chevalierlabsas.kashier.core.utils.formatDateToIndonesian
import org.chevalierlabsas.kashier.history.domain.History
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun HistoryCard(
    modifier: Modifier = Modifier,
    history: History
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            InfoRow(
                label = "Total Harga",
                value = formatCurrency(history.totalPrices)
            )
            InfoRow(
                label = "Total Barang",
                value = history.totalItems.toString()
            )
            InfoRow(
                label = "Tanggal",
                value = formatDateToIndonesian(history.date)
            )
        }
    }
}

@Preview
@Composable
fun HistoryCardPreview() {
    Surface {
        HistoryCard(
            history = History(
                date = LocalDate(2025, 7, 1).toString(),
                totalItems = 2,
                totalPrices = 250000.0
            )
        )
    }
}