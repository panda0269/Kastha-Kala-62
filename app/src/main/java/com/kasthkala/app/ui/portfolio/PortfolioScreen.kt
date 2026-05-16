package com.kasthkala.app.ui.portfolio

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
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
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.kasthkala.app.data.local.entities.PortfolioEntity
import com.kasthkala.app.data.repository.PortfolioRepository
import com.kasthkala.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun PortfolioScreen(
    useKannada: Boolean,
    innerPadding: PaddingValues,
    repository: PortfolioRepository
) {
    val context = LocalContext.current
    val vm: PortfolioViewModel = viewModel(factory = object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return PortfolioViewModel(repository) as T
        }
    })

    val items by vm.items.collectAsState(initial = emptyList())
    val cameraUri by vm.cameraImageUri.collectAsState()

    var showAddDialog    by remember { mutableStateOf(false) }
    var showSourceMenu   by remember { mutableStateOf(false) }
    var photoTitle       by remember { mutableStateOf("") }
    var pendingUri       by remember { mutableStateOf<android.net.Uri?>(null) }
    var deleteTarget     by remember { mutableStateOf<PortfolioEntity?>(null) }

    // Gallery picker
    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            pendingUri = it
            showAddDialog = true
        }
    }

    // Camera capture
    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && cameraUri != null) {
            pendingUri = cameraUri
            showAddDialog = true
        }
    }

    // Camera permission
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val uri = vm.createCameraUri(context)
            cameraLauncher.launch(uri)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(bottom = innerPadding.calculateBottomPadding())
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(Color(0xFF10182C), BackgroundDark)))
                    .padding(top = 48.dp, start = 20.dp, end = 20.dp, bottom = 20.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Collections, null, tint = InfoBlue, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            if (useKannada) "ನನ್ನ ಪೋರ್ಟ್‌ಫೋಲಿಯೊ" else "My Portfolio",
                            style = MaterialTheme.typography.headlineLarge, color = OnSurfacePrimary
                        )
                    }
                    Text(
                        if (useKannada) "ನಿಮ್ಮ ಕೆಲಸಗಳ ಫೋಟೋ ಸಂಗ್ರಹ" else "Your finished work gallery",
                        style = MaterialTheme.typography.bodyMedium, color = OnSurfaceSecondary
                    )
                }
            }

            if (items.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.AddPhotoAlternate, null, tint = OnSurfaceMuted,
                            modifier = Modifier.size(80.dp))
                        Spacer(Modifier.height(16.dp))
                        Text(
                            if (useKannada) "ಯಾವುದೇ ಫೋಟೋ ಇಲ್ಲ" else "No photos yet",
                            style = MaterialTheme.typography.titleMedium, color = OnSurfaceMuted
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            if (useKannada) "ಕೆಳಗಿನ + ಬಟನ್ ಒತ್ತಿ ಫೋಟೋ ಸೇರಿಸಿ" else "Tap + below to add your work",
                            style = MaterialTheme.typography.bodySmall, color = OnSurfaceMuted
                        )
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
                    items(items, key = { it.id }) { item ->
                        PortfolioCard(
                            item = item,
                            onLongPress = { deleteTarget = item }
                        )
                    }
                }
            }
        }

        // FAB
        FloatingActionButton(
            onClick = { showSourceMenu = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            containerColor = WoodAmber,
            contentColor = BackgroundDark
        ) {
            Icon(Icons.Filled.Add, contentDescription = if (useKannada) "ಫೋಟೋ ಸೇರಿಸಿ" else "Add Photo")
        }
    }

    // Source chooser dialog
    if (showSourceMenu) {
        AlertDialog(
            onDismissRequest = { showSourceMenu = false },
            title = {
                Text(if (useKannada) "ಫೋಟೋ ಸೇರಿಸಿ" else "Add Photo",
                    style = MaterialTheme.typography.titleLarge, color = OnSurfacePrimary)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Camera option
                    OutlinedButton(
                        onClick = {
                            showSourceMenu = false
                            val hasPerm = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                                    PackageManager.PERMISSION_GRANTED
                            if (hasPerm) {
                                val uri = vm.createCameraUri(context)
                                cameraLauncher.launch(uri)
                            } else {
                                permissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = WoodAmber)
                    ) {
                        Icon(Icons.Filled.CameraAlt, null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (useKannada) "ಕ್ಯಾಮೆರಾದಿಂದ ತೆಗೆಯಿರಿ" else "Take Photo (Camera)")
                    }
                    // Gallery option
                    OutlinedButton(
                        onClick = {
                            showSourceMenu = false
                            galleryLauncher.launch("image/*")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = InfoBlue)
                    ) {
                        Icon(Icons.Filled.PhotoLibrary, null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (useKannada) "ಗ್ಯಾಲರಿಯಿಂದ ಆರಿಸಿ" else "Choose from Gallery")
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showSourceMenu = false }) {
                    Text(if (useKannada) "ರದ್ದು" else "Cancel", color = OnSurfaceMuted)
                }
            },
            containerColor = CardDark
        )
    }

    // Title input dialog
    if (showAddDialog && pendingUri != null) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false; pendingUri = null; photoTitle = "" },
            title = {
                Text(if (useKannada) "ಫೋಟೋ ಶೀರ್ಷಿಕೆ" else "Photo Title",
                    color = OnSurfacePrimary)
            },
            text = {
                OutlinedTextField(
                    value = photoTitle,
                    onValueChange = { photoTitle = it },
                    label = { Text(if (useKannada) "ಉದಾ: ಕಿಂಗ್ ಮಂಚ - ರಾಮ ಅವರ ಮನೆ" else "e.g. King Bed - Sharma House") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = WoodAmber, unfocusedBorderColor = OnSurfaceMuted,
                        cursorColor = WoodAmber, focusedTextColor = OnSurfacePrimary,
                        unfocusedTextColor = OnSurfacePrimary,
                        focusedContainerColor = CardElevated, unfocusedContainerColor = CardElevated
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        vm.addItemFromUri(pendingUri!!, photoTitle.ifEmpty { "My Work" })
                        showAddDialog = false; pendingUri = null; photoTitle = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = WoodAmber)
                ) {
                    Text(if (useKannada) "ಉಳಿಸಿ" else "Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false; pendingUri = null; photoTitle = "" }) {
                    Text(if (useKannada) "ರದ್ದು" else "Cancel", color = OnSurfaceMuted)
                }
            },
            containerColor = CardDark
        )
    }

    // Delete confirmation
    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text(if (useKannada) "ಫೋಟೋ ಅಳಿಸಿ" else "Delete Photo", color = OnSurfacePrimary) },
            text = {
                Text(
                    if (useKannada) "'${target.title}' ಅಳಿಸಲಾಗುವುದೇ?" else "Delete '${target.title}'?",
                    color = OnSurfaceSecondary
                )
            },
            confirmButton = {
                TextButton(onClick = { vm.deleteItem(target.id); deleteTarget = null }) {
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

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun PortfolioCard(
    item: PortfolioEntity,
    onLongPress: () -> Unit
) {
    val dateStr = remember(item.createdAt) {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(item.createdAt))
    }
    Card(
        shape  = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark),
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(onLongClick = onLongPress, onClick = {})
    ) {
        Box {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(item.imagePath).crossfade(true).build(),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color(0xCC000000)),
                            startY = 80f
                        )
                    )
            )
            // Long-press hint badge
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp)
                    .background(Color(0x66000000), CircleShape)
                    .padding(4.dp)
            ) {
                Icon(Icons.Filled.MoreVert, null, tint = Color.White, modifier = Modifier.size(16.dp))
            }
        }
        Column(modifier = Modifier.padding(10.dp)) {
            Text(item.title, style = MaterialTheme.typography.labelLarge, color = OnSurfacePrimary,
                maxLines = 1)
            Text(dateStr, style = MaterialTheme.typography.labelSmall, color = OnSurfaceMuted)
        }
    }
}
