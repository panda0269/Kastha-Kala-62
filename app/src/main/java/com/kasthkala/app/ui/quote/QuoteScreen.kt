package com.kasthkala.app.ui.quote

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kasthkala.app.data.repository.QuoteRepository
import com.kasthkala.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuoteScreen(
    useKannada: Boolean,
    innerPadding: PaddingValues,
    prefilledMaterial: Float = 0f,
    prefilledDesign: String = "",
    repository: QuoteRepository,
    onViewSaved: () -> Unit,
) {
    val vm: QuoteViewModel = viewModel(factory = object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return QuoteViewModel(repository) as T
        }
    })

    LaunchedEffect(prefilledMaterial, prefilledDesign) {
        if (prefilledMaterial > 0f) vm.setMaterialCost(prefilledMaterial.toInt().toString())
        if (prefilledDesign.isNotEmpty()) vm.setDesignName(prefilledDesign)
    }

    val customerName  by vm.customerName.collectAsState()
    val designName    by vm.designName.collectAsState()
    val materialCost  by vm.materialCost.collectAsState()
    val laborCost     by vm.laborCost.collectAsState()
    val polishCost    by vm.polishCost.collectAsState()
    val hardwareCost  by vm.hardwareCost.collectAsState()
    val marginPercent by vm.marginPercent.collectAsState()
    val notes         by vm.notes.collectAsState()
    val savedSuccess  by vm.savedSuccess.collectAsState()

    val total = vm.computeTotal()

    LaunchedEffect(savedSuccess) {
        if (savedSuccess) {
            kotlinx.coroutines.delay(2000)
            vm.clearSavedFlag()
        }
    }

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
                .background(Brush.verticalGradient(listOf(Color(0xFF1C1A10), BackgroundDark)))
                .padding(top = 48.dp, start = 20.dp, end = 20.dp, bottom = 20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.RequestQuote, null, tint = WoodGold, modifier = Modifier.size(28.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (useKannada) "ಬೆಲೆ ಉದ್ಧರಣ" else "Price Quote",
                        style = MaterialTheme.typography.headlineLarge, color = OnSurfacePrimary
                    )
                }
                Text(
                    if (useKannada) "ಗ್ರಾಹಕರಿಗೆ ವೃತ್ತಿಪರ ಉದ್ಧರಣ ತಯಾರಿಸಿ" else "Generate professional quotes for customers",
                    style = MaterialTheme.typography.bodyMedium, color = OnSurfaceSecondary
                )
            }
            // View saved quotes button
            IconButton(
                onClick = onViewSaved,
                modifier = Modifier.align(Alignment.TopEnd).padding(top = 48.dp)
            ) {
                Icon(Icons.Filled.History, null, tint = WoodGold)
            }
        }

        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {

            // Customer info
            QuoteSectionCard(title = if (useKannada) "ಗ್ರಾಹಕ ಮಾಹಿತಿ" else "Customer Info") {
                QTextField(customerName, vm::setCustomerName,
                    if (useKannada) "ಗ್ರಾಹಕ ಹೆಸರು" else "Customer Name", Icons.Filled.Person)
                QTextField(designName, vm::setDesignName,
                    if (useKannada) "ವಿನ್ಯಾಸ ಹೆಸರು" else "Design Name", Icons.Filled.Chair)
            }

            // Cost inputs
            QuoteSectionCard(title = if (useKannada) "ವೆಚ್ಚ ವಿವರಗಳು (₹)" else "Cost Details (₹)") {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QTextField(
                        materialCost, vm::setMaterialCost,
                        if (useKannada) "ಮರದ ವೆಚ್ಚ" else "Material Cost",
                        Icons.Filled.Park, Modifier.weight(1f), KeyboardType.Decimal
                    )
                    QTextField(
                        laborCost, vm::setLaborCost,
                        if (useKannada) "ಕಾರ್ಮಿಕ ವೆಚ್ಚ" else "Labor Cost",
                        Icons.Filled.Engineering, Modifier.weight(1f), KeyboardType.Decimal
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QTextField(
                        polishCost, vm::setPolishCost,
                        if (useKannada) "ಪಾಲಿಶ್ ವೆಚ್ಚ" else "Polish/Finish Cost",
                        Icons.Filled.FormatPaint, Modifier.weight(1f), KeyboardType.Decimal
                    )
                    QTextField(
                        hardwareCost, vm::setHardwareCost,
                        if (useKannada) "ಹಾರ್ಡ್‌ವೇರ್ ವೆಚ್ಚ" else "Hardware Cost",
                        Icons.Filled.Settings, Modifier.weight(1f), KeyboardType.Decimal
                    )
                }
            }

            // Margin slider
            QuoteSectionCard(title = if (useKannada) "ಲಾಭ ಮಾರ್ಜಿನ್: ${marginPercent.toInt()}%" else "Profit Margin: ${marginPercent.toInt()}%") {
                Slider(
                    value = marginPercent,
                    onValueChange = vm::setMargin,
                    valueRange = 0f..40f,
                    steps = 39,
                    colors = SliderDefaults.colors(
                        thumbColor       = WoodAmber,
                        activeTrackColor = WoodAmber,
                        inactiveTrackColor = CardElevated
                    )
                )
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("0%", style = MaterialTheme.typography.labelSmall, color = OnSurfaceMuted)
                    Text("20%", style = MaterialTheme.typography.labelSmall, color = OnSurfaceMuted)
                    Text("40%", style = MaterialTheme.typography.labelSmall, color = OnSurfaceMuted)
                }
            }

            // Notes
            QuoteSectionCard(title = if (useKannada) "ಟಿಪ್ಪಣಿಗಳು" else "Notes (Optional)") {
                OutlinedTextField(
                    value = notes, onValueChange = vm::setNotes,
                    placeholder = { Text(if (useKannada) "ಯಾವುದಾದರೂ ವಿಶೇಷ ಟಿಪ್ಪಣಿ..." else "Any special notes...",
                        color = OnSurfaceMuted) },
                    modifier = Modifier.fillMaxWidth().height(80.dp),
                    shape = RoundedCornerShape(12.dp),
                    maxLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = WoodAmber, unfocusedBorderColor = OnSurfaceMuted,
                        cursorColor          = WoodAmber,
                        focusedTextColor     = OnSurfacePrimary, unfocusedTextColor = OnSurfacePrimary,
                        focusedContainerColor = CardElevated, unfocusedContainerColor = CardElevated
                    )
                )
            }

            // Total display
            Card(
                shape  = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1A10)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(if (useKannada) "ಒಟ್ಟು ಮೊತ್ತ" else "Total Amount",
                            style = MaterialTheme.typography.titleMedium, color = OnSurfaceSecondary)
                        Text(
                            if (useKannada) "${marginPercent.toInt()}% ಮಾರ್ಜಿನ್ ಸೇರಿ" else "Incl. ${marginPercent.toInt()}% margin",
                            style = MaterialTheme.typography.bodySmall, color = OnSurfaceMuted
                        )
                    }
                    Text(
                        "₹${"%,.0f".format(total)}",
                        style = MaterialTheme.typography.displayMedium,
                        color = if (total > 0) WoodAmber else OnSurfaceMuted
                    )
                }
            }

            // Save button
            Button(
                onClick  = { vm.saveQuote() },
                enabled  = (total > 0f) && customerName.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape    = RoundedCornerShape(16.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = WoodAmber)
            ) {
                Icon(Icons.Filled.Save, null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(if (useKannada) "ಉದ್ಧರಣ ಉಳಿಸಿ" else "Save Quote",
                    style = MaterialTheme.typography.titleMedium)
            }

            // Success snackbar
            AnimatedVisibility(visible = savedSuccess, enter = fadeIn(), exit = fadeOut()) {
                Card(
                    shape  = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = SuccessGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.CheckCircle, null, tint = Color.White)
                        Spacer(Modifier.width(8.dp))
                        Text(if (useKannada) "ಉದ್ಧರಣ ಯಶಸ್ವಿಯಾಗಿ ಉಳಿಸಲಾಗಿದೆ!" else "Quote saved successfully!",
                            color = Color.White, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun QuoteSectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape  = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = WoodGold)
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier.fillMaxWidth(),
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange,
        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
        leadingIcon = { Icon(icon, null, tint = WoodGold, modifier = Modifier.size(18.dp)) },
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor   = WoodGold,   unfocusedBorderColor = OnSurfaceMuted,
            cursorColor          = WoodGold,
            focusedTextColor     = OnSurfacePrimary, unfocusedTextColor = OnSurfacePrimary,
            focusedContainerColor = CardElevated, unfocusedContainerColor = CardElevated,
            focusedLabelColor    = WoodGold,   unfocusedLabelColor = OnSurfaceMuted
        )
    )
}
