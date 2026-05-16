package com.kasthkala.app.ui.estimator

import androidx.lifecycle.ViewModel
import com.kasthkala.app.data.model.WoodType
import com.kasthkala.app.data.model.WoodTypes
import com.kasthkala.app.utils.EstimationResult
import com.kasthkala.app.utils.EstimationUtils
import com.kasthkala.app.utils.FurnitureType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class EstimatorViewModel : ViewModel() {
    val woodTypes: List<WoodType> = WoodTypes.all

    private val _length  = MutableStateFlow("")
    private val _width   = MutableStateFlow("")
    private val _height  = MutableStateFlow("")
    private val _selectedWood    = MutableStateFlow(WoodTypes.all.first())
    private val _selectedType    = MutableStateFlow(FurnitureType.CABINET)
    private val _result          = MutableStateFlow<EstimationResult?>(null)
    private val _designName      = MutableStateFlow("")

    val length: StateFlow<String>          = _length
    val width:  StateFlow<String>          = _width
    val height: StateFlow<String>          = _height
    val selectedWood: StateFlow<WoodType>  = _selectedWood
    val selectedType: StateFlow<FurnitureType> = _selectedType
    val result: StateFlow<EstimationResult?>   = _result
    val designName: StateFlow<String>      = _designName

    fun setLength(v: String)  { _length.value = v }
    fun setWidth(v: String)   { _width.value = v }
    fun setHeight(v: String)  { _height.value = v }
    fun setWood(w: WoodType)  { _selectedWood.value = w }
    fun setType(t: FurnitureType) { _selectedType.value = t }
    fun setDesignName(n: String)  { _designName.value = n }

    fun calculate() {
        val l = _length.value.toFloatOrNull() ?: return
        val w = _width.value.toFloatOrNull()  ?: return
        val h = _height.value.toFloatOrNull() ?: return
        if ((l <= 0f) || (w <= 0f) || (h <= 0f)) return

        _result.value = EstimationUtils.estimate(
            type         = _selectedType.value,
            length       = l,
            width        = w,
            height       = h,
            pricePerSqFt = _selectedWood.value.pricePerSqFt,
            woodName     = _selectedWood.value.nameEn,
        )
    }

    fun reset() {
        _length.value = ""; _width.value = ""; _height.value = ""
        _result.value = null
    }
}
