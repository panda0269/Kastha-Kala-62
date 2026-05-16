package com.kasthkala.app.ui.quote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kasthkala.app.data.local.entities.QuoteEntity
import com.kasthkala.app.data.repository.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class QuoteViewModel(private val repository: QuoteRepository) : ViewModel() {
    private val _customerName  = MutableStateFlow("")
    private val _designName    = MutableStateFlow("")
    private val _woodType      = MutableStateFlow("")
    private val _materialCost  = MutableStateFlow("")
    private val _laborCost     = MutableStateFlow("")
    private val _polishCost    = MutableStateFlow("")
    private val _hardwareCost  = MutableStateFlow("")
    private val _marginPercent = MutableStateFlow(15f)
    private val _notes         = MutableStateFlow("")
    private val _savedSuccess  = MutableStateFlow(value = false)

    val customerName:  StateFlow<String>  = _customerName
    val designName:    StateFlow<String>  = _designName
    val woodType:      StateFlow<String>  = _woodType
    val materialCost:  StateFlow<String>  = _materialCost
    val laborCost:     StateFlow<String>  = _laborCost
    val polishCost:    StateFlow<String>  = _polishCost
    val hardwareCost:  StateFlow<String>  = _hardwareCost
    val marginPercent: StateFlow<Float>   = _marginPercent
    val notes:         StateFlow<String>  = _notes
    val savedSuccess:  StateFlow<Boolean> = _savedSuccess

    fun setCustomerName(v: String) { _customerName.value = v }
    fun setDesignName(v: String)   { _designName.value = v }
    fun setWoodType(v: String)     { _woodType.value = v }
    fun setMaterialCost(v: String) { _materialCost.value = v }
    fun setLaborCost(v: String)    { _laborCost.value = v }
    fun setPolishCost(v: String)   { _polishCost.value = v }
    fun setHardwareCost(v: String) { _hardwareCost.value = v }
    fun setMargin(v: Float)        { _marginPercent.value = v }
    fun setNotes(v: String)        { _notes.value = v }

    fun computeTotal(): Float {
        val m  = _materialCost.value.toFloatOrNull() ?: 0f
        val l  = _laborCost.value.toFloatOrNull()    ?: 0f
        val p  = _polishCost.value.toFloatOrNull()   ?: 0f
        val h  = _hardwareCost.value.toFloatOrNull() ?: 0f
        val margin = _marginPercent.value / 100f
        return (m + l + p + h) * (1f + margin)
    }

    fun saveQuote() {
        val total = computeTotal()
        if (total <= 0f) return
        viewModelScope.launch {
            repository.saveQuote(
                QuoteEntity(
                    customerName  = _customerName.value,
                    designName    = _designName.value,
                    woodType      = _woodType.value,
                    materialCost  = _materialCost.value.toFloatOrNull() ?: 0f,
                    laborCost     = _laborCost.value.toFloatOrNull()    ?: 0f,
                    polishCost    = _polishCost.value.toFloatOrNull()   ?: 0f,
                    hardwareCost  = _hardwareCost.value.toFloatOrNull() ?: 0f,
                    marginPercent = _marginPercent.value,
                    totalAmount   = total,
                    notes         = _notes.value,
                )
            )
            _savedSuccess.value = true
        }
    }

    fun clearSavedFlag() { _savedSuccess.value = false }
}
