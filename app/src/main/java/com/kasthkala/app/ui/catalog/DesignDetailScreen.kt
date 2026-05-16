package com.kasthkala.app.ui.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.kasthkala.app.data.repository.DesignRepository
import com.kasthkala.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DesignDetailScreen(
    designId: Int,
    useKannada: Boolean,
    onBack: () -> Unit,
    onEstimate: (String) -> Unit,
    vm: CatalogViewModel = viewModel()
) {
    val context = LocalContext.current
    val design = DesignRepository.getById(designId) ?: return
    val favorites by vm.favorites.collectAsState()
    val isFavorite = favorites.contains(designId)

    LaunchedEffect(Unit) { vm.loadFavorites(context) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Hero Image ───────────────────────────────────────────────────────
        Box(modifier = Modifier.fillMaxWidth().height(320.dp)) {
            AsyncImage(
                model = ImageRequest.Builder(context).data(design.imageUrl).crossfade(true).build(),
                contentDescription = design.nameEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            // Gradient overlay
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(
                        listOf(Color(0x66000000), Color.Transparent, BackgroundDark),
                        endY = 320f
                    )
                )
            )
            // Back button
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .padding(top = 48.dp, start = 12.dp)
                    .align(Alignment.TopStart)
                    .background(Color(0x88000000), RoundedCornerShape(12.dp))
            ) {
                Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
            }
            // Favorite button
            IconButton(
                onClick = { vm.toggleFavorite(context, designId) },
                modifier = Modifier
                    .padding(top = 48.dp, end = 12.dp)
                    .align(Alignment.TopEnd)
                    .background(Color(0x88000000), RoundedCornerShape(12.dp))
            ) {
                Icon(
                    if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    null,
                    tint = if (isFavorite) FavoriteRed else Color.White
                )
            }
            // Category badge at bottom
            Box(
                Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
                    .background(WoodAmber, RoundedCornerShape(10.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    "${design.category.emoji} ${if (useKannada) design.category.displayNameKn else design.category.displayNameEn}",
                    style = MaterialTheme.typography.labelMedium, color = BackgroundDark
                )
            }
        }

        // ── Content ─────────────────────────────────────────────────────────
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = if (useKannada) design.nameKn else design.nameEn,
                style = MaterialTheme.typography.headlineLarge,
                color = OnSurfacePrimary
            )
            Spacer(Modifier.height(8.dp))

            // Style tags
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                design.styleTags.forEach { tag ->
                    Box(
                        Modifier.background(CardElevated, RoundedCornerShape(8.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(tag, style = MaterialTheme.typography.labelMedium, color = WoodGold)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))

            // Description
            Text(
                text = if (useKannada) "ವಿವರಣೆ" else "Description",
                style = MaterialTheme.typography.titleMedium, color = WoodAmber
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (useKannada) design.descriptionKn else design.descriptionEn,
                style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceSecondary,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )
            Spacer(Modifier.height(20.dp))

            // Dimensions card
            Text(
                text = if (useKannada) "ಅಳತೆಗಳು" else "Default Dimensions",
                style = MaterialTheme.typography.titleMedium, color = WoodAmber
            )
            Spacer(Modifier.height(8.dp))
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardDark)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    DimensionItem("L", "${design.defaultLength} ft", useKannada)
                    VerticalDivider(modifier = Modifier.height(48.dp), color = OnSurfaceMuted)
                    DimensionItem("W", "${design.defaultWidth} ft", useKannada)
                    VerticalDivider(modifier = Modifier.height(48.dp), color = OnSurfaceMuted)
                    DimensionItem("H", "${design.defaultHeight} ft", useKannada)
                }
            }
            Spacer(Modifier.height(24.dp))

            // CTA Buttons
            Button(
                onClick  = { onEstimate(design.nameEn) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape    = RoundedCornerShape(16.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = WoodAmber)
            ) {
                Icon(Icons.Filled.Calculate, null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    if (useKannada) "ಈ ವಿನ್ಯಾಸಕ್ಕೆ ಅಂದಾಜು ಮಾಡಿ" else "Estimate This Design",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(Modifier.height(80.dp))
        }
    }
}

@Composable
private fun DimensionItem(label: String, value: String, useKannada: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = OnSurfaceMuted)
        Spacer(Modifier.height(4.dp))
        Text(value, style = MaterialTheme.typography.titleMedium, color = OnSurfacePrimary)
    }
}
