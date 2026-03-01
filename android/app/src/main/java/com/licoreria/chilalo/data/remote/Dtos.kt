package com.licoreria.chilalo.data.remote

// ── Paginación ──────────────────────────────────────────────────────────────
data class PagedData<T>(
    val content: List<T> = emptyList(),
    val totalElements: Long = 0,
    val totalPages: Int = 0,
    val number: Int = 0,
    val size: Int = 0
)

// ── Categoría ────────────────────────────────────────────────────────────────
data class CategoriaDto(
    val id: Long = 0,
    val nombre: String = "",
    val activa: Boolean = true
)

// ── Producto ─────────────────────────────────────────────────────────────────
data class ProductoDto(
    val id: Long = 0,
    val codigoBarras: String? = null,
    val nombre: String = "",
    val marca: String? = null,
    val categoriaId: Long? = null,
    val categoria: CategoriaDto? = null,
    val precioVenta: Double = 0.0,
    val stockActual: Int = 0,
    val stockMinimo: Int? = null,
    val stockMaximo: Int? = null,
    val activo: Boolean = true,
    val fechaVencimiento: String? = null
)

// ── Cliente ──────────────────────────────────────────────────────────────────
data class ClienteDto(
    val id: Long = 0,
    val tipoDocumento: String = "",
    val numeroDocumento: String = "",
    val nombre: String = "",
    val telefono: String? = null,
    val email: String? = null,
    val puntosFidelizacion: Int = 0
)

// ── Venta ────────────────────────────────────────────────────────────────────
data class VentaDto(
    val id: Long = 0,
    val numeroVenta: String = "",
    val fecha: String? = null,
    val subtotal: Double = 0.0,
    val descuento: Double = 0.0,
    val impuesto: Double = 0.0,
    val total: Double = 0.0,
    val formaPago: String = "",
    val estado: String = "",
    val observaciones: String? = null,
    val cliente: ClienteDto? = null
)

// ── Dashboard ─────────────────────────────────────────────────────────────────
data class DashboardDto(
    val ventasHoy: Double = 0.0,
    val gananciasHoy: Double = 0.0,
    val transaccionesHoy: Long = 0,
    val productosActivos: Long = 0,
    val productosStockBajo: Long = 0,
    val productosProximosVencer: Long = 0
)

// ── Movimiento de inventario ──────────────────────────────────────────────────
data class MovimientoDto(
    val id: Long = 0,
    val tipoMovimiento: String = "",
    val cantidad: Int = 0,
    val motivo: String? = null,
    val fecha: String? = null
)
