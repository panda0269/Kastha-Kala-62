package com.kasthkala.app.ui.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.kasthkala.app.data.model.FurnitureCategory
import com.kasthkala.app.data.model.FurnitureDesign
import com.kasthkala.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    useKannada: Boolean,
    innerPadding: PaddingValues,
    onDesignClick: (Int) -> Unit,
    onEstimateClick: (String) -> Unit,
    vm: CatalogViewModel = viewModel(),
) {
    val context = LocalContext.current
    val designs by vm.filteredDesigns.collectAsState()
    val favorites by vm.favorites.collectAsState()
    val selectedCategory by vm.selectedCategory.collectAsState()
    val searchQuery by vm.searchQuery.collectAsState()

    LaunchedEffect(Unit) { vm.loadFavorites(context) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(bottom = innerPadding.calculateBottomPadding())
    ) {
        // ── Header ──────────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF2C1810), BackgroundDark))
                )
                .padding(top = 48.dp, start = 20.dp, end = 20.dp, bottom = 16.dp)
        ) {
            Column {
                Text(
                    text = if (useKannada) "ಕಾಷ್ಠ ಕಲಾ" else "Kasth Kala",
                    style = MaterialTheme.typography.displayMedium,
                    color = WoodAmber
                )
                Text(
                    text = if (useKannada) "ಆಧುನಿಕ ಮರಗೆಲಸ ವಿನ್ಯಾಸಗಳು" else "Modern Furniture Designs",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceSecondary
                )
            }
        }

        // ── Search ──────────────────────────────────────────────────────────
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { vm.setSearch(it) },
            placeholder = {
                Text(if (useKannada) "ವಿನ್ಯಾಸ ಹುಡುಕಿ..." else "Search designs...",
                    color = OnSurfaceMuted)
            },
            leadingIcon = { Icon(Icons.Filled.Search, null, tint = WoodAmber) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { vm.setSearch("") }) {
                        Icon(Icons.Filled.Close, null, tint = OnSurfaceSecondary)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WoodAmber,
                unfocusedBorderColor = OnSurfaceMuted,
                cursorColor          = WoodAmber,
                focusedTextColor     = OnSurfacePrimary,
                unfocusedTextColor   = OnSurfacePrimary,
                focusedContainerColor   = CardDark,
                unfocusedContainerColor = CardDark
            ),
            singleLine = true
        )

        // ── Category Chips ───────────────────────────────────────────────────
        ScrollableChipRow(
            categories = FurnitureCategory.entries,
            selected = selectedCategory,
            useKannada = useKannada,
            onSelect = { vm.setCategory(it) }
        )

        // ── Design Grid ─────────────────────────────────────────────────────
        if (designs.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.SearchOff, null, tint = OnSurfaceMuted,
                        modifier = Modifier.size(64.dp))
                    Spacer(Modifier.height(12.dp))
                    Text(if (useKannada) "ಯಾವುದೂ ಸಿಗಲಿಲ್ಲ" else "No designs found",
                        color = OnSurfaceMuted)
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(designs, key = { it.id }) { design ->
                    DesignCard(
                        design     = design,
                        useKannada = useKannada,
                        isFavorite = favorites.contains(design.id),
                        onCardClick      = { onDesignClick(design.id) },
                        onFavoriteClick  = { vm.toggleFavorite(context, design.id) },
                        onEstimateClick  = { onEstimateClick(design.nameEn) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ScrollableChipRow(
    categories: List<FurnitureCategory>,
    selected: FurnitureCategory,
    useKannada: Boolean,
    onSelect: (FurnitureCategory) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Wrap in horizontal scroll
        androidx.compose.foundation.lazy.LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories.size) { i ->
                val cat = categories[i]
                val isSelected = cat == selected
                FilterChip(
                    selected = isSelected,
                    onClick  = { onSelect(cat) },
                    label = {
                        Text(
                            "${cat.emoji} ${if (useKannada) cat.displayNameKn else cat.displayNameEn}",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = WoodAmber,
                        selectedLabelColor     = BackgroundDark,
                        containerColor         = CardDark,
                        labelColor             = OnSurfaceSecondary
                    )
                )
            }
        }
    }
}

@Composable
fun DesignCard(
    design: FurnitureDesign,
    useKannada: Boolean,
    isFavorite: Boolean,
    onCardClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onEstimateClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCardClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box {
            // Furniture Image
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(design.imageUrl)
                    .crossfade(enable = true)
                    .build(),
                contentDescription = design.nameEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )
            // Gradient overlay
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color(0xCC000000)),
                            startY = 60f
                        )
                    )
            )
            // Favorite button
            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .size(36.dp)
                    .background(Color(0x88000000), CircleShape)
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) FavoriteRed else Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            // Category badge
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
                    .background(WoodAmber.copy(alpha = 0.9f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = if (useKannada) design.category.displayNameKn else design.category.displayNameEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = BackgroundDark
                )
            }
        }

        // Info section
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = if (useKannada) design.nameKn else design.nameEn,
                style = MaterialTheme.typography.titleMedium,
                color = OnSurfacePrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(4.dp))
            // Style tags
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                design.styleTags.take(2).forEach { tag ->
                    Box(
                        Modifier
                            .background(TagSurface, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(tag, style = MaterialTheme.typography.labelSmall, color = WoodGold)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            // Estimate button
            Button(
                onClick = onEstimateClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WoodAmber),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Icon(Icons.Filled.Calculate, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(
                    if (useKannada) "ಅಂದಾಜು" else "Estimate",
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}
