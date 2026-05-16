package com.kasthkala.app.ui.estimator

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kasthkala.app.data.model.WoodType
import com.kasthkala.app.ui.theme.*
import com.kasthkala.app.utils.FurnitureType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstimatorScreen(
    useKannada: Boolean,
    innerPadding: PaddingValues,
    prefilledName: String = "",
    onAddToQuote: (Float, String) -> Unit,
    vm: EstimatorViewModel = viewModel()
) {
    LaunchedEffect(prefilledName) {
        if (prefilledName.isNotEmpty()) vm.setDesignName(prefilledName)
    }

    val length by vm.length.collectAsState()
    val width  by vm.width.collectAsState()
    val height by vm.height.collectAsState()
    val wood   by vm.selectedWood.collectAsState()
    val type   by vm.selectedType.collectAsState()
    val result by vm.result.collectAsState()
    val name   by vm.designName.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .verticalScroll(rememberScrollState())
            .padding(bottom = innerPadding.calculateBottomPadding())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color(0xFF1A2C10), BackgroundDark)))
                .padding(top = 48.dp, start = 20.dp, end = 20.dp, bottom = 20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Calculate, null, tint = WoodAmber, modifier = Modifier.size(28.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (useKannada) "ಅಂದಾಜು ಕ್ಯಾಲ್ಕುಲೇಟರ್" else "Material Estimator",
                        style = MaterialTheme.typography.headlineLarge, color = OnSurfacePrimary
                    )
                }
                Text(
                    if (useKannada) "ಮರದ ಅಂದಾಜು ಮತ್ತು ವೆಚ್ಚ ಲೆಕ್ಕ ಹಾಕಿ" else "Calculate wood area and cost instantly",
                    style = MaterialTheme.typography.bodyMedium, color = OnSurfaceSecondary
                )
            }
        }

        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

            // Design name (optional)
            SectionCard(title = if (useKannada) "ವಿನ್ಯಾಸ ಹೆಸರು" else "Design Name") {
                KKTextField(
                    value = name,
                    onValueChange = vm::setDesignName,
                    label = if (useKannada) "ವಿನ್ಯಾಸ / ಗ್ರಾಹಕ ಹೆಸರು" else "Design / Customer Name",
                    icon = Icons.AutoMirrored.Filled.Label
                )
            }

            // Furniture type selector
            SectionCard(title = if (useKannada) "ಪೀಠೋಪಕರಣ ಪ್ರಕಾರ" else "Furniture Type") {
                FurnitureTypeGrid(selected = type, useKannada = useKannada, onSelect = vm::setType)
            }

            // Dimensions
            SectionCard(title = if (useKannada) "ಅಳತೆಗಳು (ಅಡಿಗಳಲ್ಲಿ)" else "Dimensions (in Feet)") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    KKTextField(
                        value = length, onValueChange = vm::setLength,
                        label = if (useKannada) "ಉದ್ದ" else "Length",
                        icon = Icons.Filled.Straighten, modifier = Modifier.weight(1f),
                        keyboardType = KeyboardType.Decimal
                    )
                    KKTextField(
                        value = width, onValueChange = vm::setWidth,
                        label = if (useKannada) "ಅಗಲ" else "Width",
                        icon = Icons.Filled.Straighten, modifier = Modifier.weight(1f),
                        keyboardType = KeyboardType.Decimal
                    )
                    KKTextField(
                        value = height, onValueChange = vm::setHeight,
                        label = if (useKannada) "ಎತ್ತರ" else "Height",
                        icon = Icons.Filled.Height, modifier = Modifier.weight(1f),
                        keyboardType = KeyboardType.Decimal
                    )
                }
            }

            // Wood type
            SectionCard(title = if (useKannada) "ಮರದ ಪ್ರಕಾರ" else "Wood Type") {
                WoodTypeDropdown(selected = wood, options = vm.woodTypes, useKannada = useKannada, onSelect = vm::setWood)
            }

            // Calculate button
            Button(
                onClick = { vm.calculate() },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WoodAmber)
            ) {
                Icon(Icons.Filled.Functions, null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    if (useKannada) "ಲೆಕ್ಕ ಹಾಕಿ" else "Calculate",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            // Result card
            AnimatedVisibility(
                visible = result != null,
                enter = slideInVertically() + fadeIn(),
                exit  = slideOutVertically() + fadeOut()
            ) {
                result?.let { r ->
                    Card(
                        shape  = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A2C10)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                if (useKannada) "ಅಂದಾಜು ಫಲಿತಾಂಶ" else "Estimation Result",
                                style = MaterialTheme.typography.titleLarge, color = SuccessGreen
                            )
                            HorizontalDivider(color = SuccessGreen.copy(alpha = 0.3f))

                            ResultRow(
                                label = if (useKannada) "ಮೇಲ್ಮೈ ವಿಸ್ತೀರ್ಣ" else "Surface Area",
                                value = "%.2f sq ft".format(r.surfaceAreaSqFt),
                                icon = Icons.Filled.SquareFoot
                            )
                            ResultRow(
                                label = if (useKannada) "4×8 ಶೀಟ್ ಸಂಖ್ಯೆ" else "Sheets Needed (4×8 ft)",
                                value = "${r.panelCount} sheets",
                                icon = Icons.Filled.Layers
                            )
                            ResultRow(
                                label = if (useKannada) "ಮರದ ಪ್ರಕಾರ" else "Wood Type",
                                value = if (useKannada) wood.nameKn else r.woodTypeName,
                                icon = Icons.Filled.Park
                            )
                            ResultRow(
                                label = if (useKannada) "ಬೆಲೆ (ಚ.ಅಡಿಗೆ)" else "Price / sq ft",
                                value = "₹%.0f".format(r.pricePerSqFt),
                                icon = Icons.Filled.CurrencyRupee
                            )
                            HorizontalDivider(color = WoodAmber.copy(alpha = 0.4f))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    if (useKannada) "ಒಟ್ಟು ಮರದ ವೆಚ್ಚ" else "Total Wood Cost",
                                    style = MaterialTheme.typography.titleMedium, color = OnSurfacePrimary
                                )
                                Text(
                                    "₹%.0f".format(r.woodCostRs),
                                    style = MaterialTheme.typography.headlineMedium, color = WoodAmber
                                )
                            }

                            Button(
                                onClick = { onAddToQuote(r.woodCostRs, name.ifEmpty { r.woodTypeName }) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                            ) {
                                Icon(Icons.Filled.AddShoppingCart, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(if (useKannada) "ಉದ್ಧರಣಕ್ಕೆ ಸೇರಿಸಿ" else "Add to Quote",
                                    color = Color.White)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape  = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = WoodAmber)
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun KKTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier.fillMaxWidth(),
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange,
        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
        leadingIcon = { Icon(icon, null, tint = WoodAmber, modifier = Modifier.size(20.dp)) },
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor   = WoodAmber,
            unfocusedBorderColor = OnSurfaceMuted,
            cursorColor          = WoodAmber,
            focusedTextColor     = OnSurfacePrimary,
            unfocusedTextColor   = OnSurfacePrimary,
            focusedContainerColor   = CardElevated,
            unfocusedContainerColor = CardElevated,
            focusedLabelColor    = WoodAmber,
            unfocusedLabelColor  = OnSurfaceMuted
        )
    )
}

@Composable
private fun FurnitureTypeGrid(
    selected: FurnitureType,
    useKannada: Boolean,
    onSelect: (FurnitureType) -> Unit
) {
    val types = mapOf(
        FurnitureType.SOFA     to Pair("🛋️", if (useKannada) "ಸೋಫಾ" else "Sofa"),
        FurnitureType.BED      to Pair("🛏️", if (useKannada) "ಮಂಚ" else "Bed"),
        FurnitureType.CABINET  to Pair("🗄️", if (useKannada) "ಕ್ಯಾಬಿನೆಟ್" else "Cabinet"),
        FurnitureType.TABLE    to Pair("🍽️", if (useKannada) "ಮೇಜು" else "Table"),
        FurnitureType.WARDROBE to Pair("🚪", if (useKannada) "ಅಲಮಾರ" else "Wardrobe")
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        types.entries.forEach { (t, pair) ->
            val isSelected = t == selected
            FilterChip(
                selected = isSelected,
                onClick  = { onSelect(t) },
                label = { Text("${pair.first}\n${pair.second}", style = MaterialTheme.typography.labelSmall) },
                modifier = Modifier.weight(1f),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = WoodAmber,
                    selectedLabelColor     = BackgroundDark,
                    containerColor         = CardElevated,
                    labelColor             = OnSurfaceSecondary
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WoodTypeDropdown(
    selected: WoodType,
    options: List<WoodType>,
    useKannada: Boolean,
    onSelect: (WoodType) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
        OutlinedTextField(
            value = if (useKannada) "${selected.nameKn} — ₹${selected.pricePerSqFt.toInt()}/sq ft"
                    else "${selected.nameEn} — ₹${selected.pricePerSqFt.toInt()}/sq ft",
            onValueChange = {},
            readOnly = true,
            label = { Text(if (useKannada) "ಮರದ ಪ್ರಕಾರ" else "Select Wood", color = OnSurfaceMuted) },
            leadingIcon = { Icon(Icons.Filled.Park, null, tint = WoodAmber) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WoodAmber,
                unfocusedBorderColor = OnSurfaceMuted,
                focusedTextColor     = OnSurfacePrimary,
                unfocusedTextColor   = OnSurfacePrimary,
                focusedContainerColor   = CardElevated,
                unfocusedContainerColor = CardElevated
            )
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(CardDark)
        ) {
            options.forEach { wood ->
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(if (useKannada) wood.nameKn else wood.nameEn,
                                style = MaterialTheme.typography.bodyMedium, color = OnSurfacePrimary)
                            Text("₹${wood.pricePerSqFt.toInt()}/sq ft · ${wood.description}",
                                style = MaterialTheme.typography.bodySmall, color = OnSurfaceMuted)
                        }
                    },
                    onClick = { onSelect(wood); expanded = false }
                )
            }
        }
    }
}

@Composable
private fun ResultRow(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = WoodGold, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(label, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceSecondary)
        }
        Text(value, style = MaterialTheme.typography.bodyMedium, color = OnSurfacePrimary)
    }
}
