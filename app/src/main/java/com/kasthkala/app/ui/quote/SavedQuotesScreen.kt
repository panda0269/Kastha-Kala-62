package com.kasthkala.app.ui.quote

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kasthkala.app.data.local.entities.QuoteEntity
import com.kasthkala.app.data.repository.QuoteRepository
import com.kasthkala.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedQuotesScreen(
    useKannada: Boolean,
    repository: QuoteRepository,
    onBack: () -> Unit
) {
    val quotes by repository.getAllQuotes().collectAsState(initial = emptyList())
    var deleteTarget by remember { mutableStateOf<QuoteEntity?>(null) }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (useKannada) "ಉಳಿಸಿದ ಉದ್ಧರಣಗಳು" else "Saved Quotes",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, null, tint = WoodAmber)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CardDark,
                    titleContentColor = OnSurfacePrimary
                )
            )
        },
        containerColor = BackgroundDark
    ) { padding ->
        if (quotes.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.ReceiptLong, null, tint = OnSurfaceMuted, modifier = Modifier.size(72.dp))
                    Spacer(Modifier.height(16.dp))
                    Text(
                        if (useKannada) "ಯಾವುದೇ ಉದ್ಧರಣ ಇಲ್ಲ" else "No saved quotes yet",
                        style = MaterialTheme.typography.titleMedium, color = OnSurfaceMuted
                    )
                    Text(
                        if (useKannada) "ಉದ್ಧರಣ ಟ್ಯಾಬ್‌ನಲ್ಲಿ ಉದ್ಧರಣ ರಚಿಸಿ" else "Create a quote from the Quote tab",
                        style = MaterialTheme.typography.bodySmall, color = OnSurfaceMuted
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(quotes, key = { it.id }) { quote ->
                    SavedQuoteCard(
                        quote = quote,
                        useKannada = useKannada,
                        onDelete = { deleteTarget = quote }
                    )
                }
            }
        }
    }

    // Delete confirmation dialog
    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text(if (useKannada) "ಉದ್ಧರಣ ಅಳಿಸಿ" else "Delete Quote", color = OnSurfacePrimary) },
            text = {
                Text(
                    if (useKannada) "${target.customerName} ಅವರ ಉದ್ಧರಣ ಅಳಿಸಲಾಗುವುದೇ?"
                    else "Delete quote for ${target.customerName}?",
                    color = OnSurfaceSecondary
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    kotlinx.coroutines.runBlocking { repository.deleteById(target.id) }
                    deleteTarget = null
                }) {
                    Text(if (useKannada) "ಅಳಿಸಿ" else "Delete", color = FavoriteRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { deleteTarget = null }) {
                    Text(if (useKannada) "ರದ್ದು" else "Cancel", color = OnSurfaceSecondary)
                }
            },
            containerColor = CardDark
        )
    }
}

@Composable
private fun SavedQuoteCard(
    quote: QuoteEntity,
    useKannada: Boolean,
    onDelete: () -> Unit
) {
    val dateStr = remember(quote.createdAt) {
        SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(quote.createdAt))
    }
    Card(
        shape  = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        quote.customerName.ifEmpty { if (useKannada) "ಗ್ರಾಹಕ" else "Customer" },
                        style = MaterialTheme.typography.titleMedium, color = OnSurfacePrimary
                    )
                    if (quote.designName.isNotEmpty()) {
                        Text(quote.designName, style = MaterialTheme.typography.bodySmall, color = WoodGold)
                    }
                    Text(dateStr, style = MaterialTheme.typography.labelSmall, color = OnSurfaceMuted)
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Filled.Delete, null, tint = FavoriteRed, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = CardElevated)
            Spacer(Modifier.height(10.dp))
            // Cost breakdown
            QuoteDetailRow(if (useKannada) "ಮರ" else "Material", "₹${quote.materialCost.toInt()}")
            QuoteDetailRow(if (useKannada) "ಕಾರ್ಮಿಕ" else "Labor",   "₹${quote.laborCost.toInt()}")
            QuoteDetailRow(if (useKannada) "ಪಾಲಿಶ್" else "Polish",   "₹${quote.polishCost.toInt()}")
            QuoteDetailRow(if (useKannada) "ಹಾರ್ಡ್‌ವೇರ್" else "Hardware","₹${quote.hardwareCost.toInt()}")
            QuoteDetailRow(if (useKannada) "ಮಾರ್ಜಿನ್" else "Margin",  "${quote.marginPercent.toInt()}%")
            Spacer(Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1C1A10), RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                    Text(if (useKannada) "ಒಟ್ಟು" else "Total",
                        style = MaterialTheme.typography.titleMedium, color = OnSurfacePrimary)
                    Text(
                        "₹${"%,.0f".format(quote.totalAmount)}",
                        style = MaterialTheme.typography.headlineMedium, color = WoodAmber
                    )
                }
            }
            if (quote.notes.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    "📝 ${quote.notes}",
                    style = MaterialTheme.typography.bodySmall, color = OnSurfaceSecondary
                )
            }
        }
    }
}

@Composable
private fun QuoteDetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = OnSurfaceMuted)
        Text(value, style = MaterialTheme.typography.bodySmall, color = OnSurfaceSecondary)
    }
}
