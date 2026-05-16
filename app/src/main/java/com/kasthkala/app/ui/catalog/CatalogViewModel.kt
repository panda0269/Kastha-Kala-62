package com.kasthkala.app.ui.catalog

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kasthkala.app.data.model.FurnitureCategory
import com.kasthkala.app.data.model.FurnitureDesign
import com.kasthkala.app.data.repository.DesignRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "favorites")
private val FAVORITES_KEY = stringSetPreferencesKey("favorite_ids")

class CatalogViewModel : ViewModel() {
    private val _selectedCategory = MutableStateFlow(FurnitureCategory.ALL)
    val selectedCategory: StateFlow<FurnitureCategory> = _selectedCategory

    private val _favorites = MutableStateFlow<Set<Int>>(emptySet())
    val favorites: StateFlow<Set<Int>> = _favorites

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    val filteredDesigns: StateFlow<List<FurnitureDesign>> =
        combine(_selectedCategory, _searchQuery) { cat, query ->
            DesignRepository.getByCategory(cat).filter { design ->
                query.isEmpty() ||
                        design.nameEn.contains(query, ignoreCase = true) ||
                        design.nameKn.contains(query, ignoreCase = true) ||
                        design.styleTags.any { it.contains(query, ignoreCase = true) }
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DesignRepository.designs)

    fun setCategory(cat: FurnitureCategory) { _selectedCategory.value = cat }
    fun setSearch(query: String) { _searchQuery.value = query }

    fun loadFavorites(context: Context) {
        viewModelScope.launch {
            context.dataStore.data.collect { prefs ->
                val ids = prefs[FAVORITES_KEY]?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
                _favorites.value = ids
            }
        }
    }

    fun toggleFavorite(context: Context, id: Int) {
        viewModelScope.launch {
            context.dataStore.edit { prefs ->
                val current = prefs[FAVORITES_KEY]?.toMutableSet() ?: mutableSetOf()
                if (current.contains(id.toString())) current.remove(id.toString())
                else current.add(id.toString())
                prefs[FAVORITES_KEY] = current
            }
        }
    }
}
