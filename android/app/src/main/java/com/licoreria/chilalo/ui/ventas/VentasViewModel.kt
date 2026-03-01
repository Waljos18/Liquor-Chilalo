package com.licoreria.chilalo.ui.ventas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.licoreria.chilalo.data.remote.VentaDto
import com.licoreria.chilalo.data.repository.VentaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

enum class VentasFiltro(val label: String, val days: Long?) {
    HOY("Hoy", 0),
    SIETE("7 días", 7),
    TREINTA("30 días", 30),
    TODO("Todos", null)
}

data class VentasUiState(
    val isLoading: Boolean = false,
    val ventas: List<VentaDto> = emptyList(),
    val filtro: VentasFiltro = VentasFiltro.HOY,
    val page: Int = 0,
    val totalPages: Int = 0,
    val error: String? = null
)

@HiltViewModel
class VentasViewModel @Inject constructor(
    private val repository: VentaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(VentasUiState())
    val uiState = _uiState.asStateFlow()

    private val fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    init {
        load()
    }

    fun setFiltro(filtro: VentasFiltro) {
        _uiState.update { it.copy(filtro = filtro) }
        load(page = 0)
    }

    fun load(page: Int = 0) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val filtro = _uiState.value.filtro
            val hoy = LocalDate.now()
            val fechaDesde = when {
                filtro.days == null -> null
                filtro.days == 0L -> hoy.format(fmt)
                else -> hoy.minusDays(filtro.days).format(fmt)
            }
            val fechaHasta = if (filtro.days != null) hoy.format(fmt) else null

            repository.getVentas(
                fechaDesde = fechaDesde,
                fechaHasta = fechaHasta,
                page = page
            )
                .onSuccess { data ->
                    val ventas = if (page == 0) data.content
                    else _uiState.value.ventas + data.content
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            ventas = ventas,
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

    fun loadNextPage() {
        val state = _uiState.value
        if (!state.isLoading && state.page + 1 < state.totalPages) {
            load(page = state.page + 1)
        }
    }
}
