package com.licoreria.chilalo.ui.clientes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.licoreria.chilalo.data.remote.ClienteDto
import com.licoreria.chilalo.data.repository.ClienteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ClientesUiState(
    val isLoading: Boolean = false,
    val clientes: List<ClienteDto> = emptyList(),
    val search: String = "",
    val page: Int = 0,
    val totalPages: Int = 0,
    val error: String? = null
)

@HiltViewModel
class ClientesViewModel @Inject constructor(
    private val repository: ClienteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClientesUiState())
    val uiState = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        load()
    }

    fun load(page: Int = 0) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val search = _uiState.value.search.takeIf { it.isNotBlank() }
            repository.getClientes(search = search, page = page)
                .onSuccess { data ->
                    val clientes = if (page == 0) data.content
                    else _uiState.value.clientes + data.content
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            clientes = clientes,
                            page = page,
                            totalPages = data.totalPages
                        )
                    }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
        }
    }

    fun onSearchChange(query: String) {
        _uiState.update { it.copy(search = query) }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400)
            load(page = 0)
        }
    }

    fun loadNextPage() {
        val state = _uiState.value
        if (!state.isLoading && state.page + 1 < state.totalPages) {
            load(page = state.page + 1)
        }
    }
}
