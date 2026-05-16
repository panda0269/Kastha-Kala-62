package com.kasthkala.app.ui.portfolio

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kasthkala.app.data.local.entities.PortfolioEntity
import com.kasthkala.app.data.repository.PortfolioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PortfolioViewModel(private val repository: PortfolioRepository) : ViewModel() {
    val items = repository.getAllItems()

    private val _cameraImageUri = MutableStateFlow<Uri?>(null)
    val cameraImageUri: StateFlow<Uri?> = _cameraImageUri

    fun createCameraUri(context: Context): Uri {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = File(context.filesDir, "portfolio")
        storageDir.mkdirs()
        val file = File(storageDir, "IMG_${timeStamp}.jpg")
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        _cameraImageUri.value = uri
        return uri
    }

    fun addItemFromUri(uri: Uri, title: String) {
        viewModelScope.launch {
            repository.addItem(
                PortfolioEntity(title = title, imagePath = uri.toString())
            )
        }
    }

    fun deleteItem(id: Int) {
        viewModelScope.launch { repository.deleteById(id) }
    }
}
