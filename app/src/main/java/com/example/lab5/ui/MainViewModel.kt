package com.example.lab5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab5.data.model.NamedApiResource
import com.example.lab5.data.model.PokemonDetail
import com.example.lab5.data.repository.MainRepository
import com.example.lab5.data.repository.MainRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Estado de la lista
data class ListUiState(
    val loading: Boolean = true,
    val items: List<NamedApiResource> = emptyList(),
    val error: String? = null
)

// Estado del detalle
data class DetailUiState(
    val loading: Boolean = true,
    val data: PokemonDetail? = null,
    val error: String? = null
)

class MainViewModel(
    private val repo: MainRepository = MainRepositoryImpl()
) : ViewModel() {

    private val _listState = MutableStateFlow(ListUiState())
    val listState: StateFlow<ListUiState> = _listState.asStateFlow()

    private val _detailState = MutableStateFlow(DetailUiState())
    val detailState: StateFlow<DetailUiState> = _detailState.asStateFlow()

    fun loadFirst100() {
        _listState.value = ListUiState(loading = true)
        viewModelScope.launch {
            repo.getFirst100()
                .onSuccess { resp -> _listState.value = ListUiState(loading = false, items = resp.results) }
                .onFailure { e -> _listState.value = ListUiState(loading = false, error = e.message ?: "Error desconocido") }
        }
    }

    fun loadDetail(name: String) {
        _detailState.value = DetailUiState(loading = true)
        viewModelScope.launch {
            repo.getDetail(name)
                .onSuccess { p -> _detailState.value = DetailUiState(loading = false, data = p) }
                .onFailure { e -> _detailState.value = DetailUiState(loading = false, error = e.message ?: "Error desconocido") }
        }
    }
}


