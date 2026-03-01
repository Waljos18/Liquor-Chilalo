package com.licoreria.chilalo.data.repository

import com.licoreria.chilalo.data.remote.PagedData
import com.licoreria.chilalo.data.remote.ProductoApi
import com.licoreria.chilalo.data.remote.ProductoDto
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductoRepository @Inject constructor(
    private val api: ProductoApi
) {
    suspend fun getProductos(
        search: String? = null,
        page: Int = 0,
        size: Int = 20
    ): Result<PagedData<ProductoDto>> = try {
        val resp = api.getProductos(search = search, activo = true, page = page, size = size)
        if (resp.success && resp.data != null) Result.success(resp.data)
        else Result.failure(Exception(resp.error?.message ?: "Error al cargar productos"))
    } catch (e: Exception) {
        Result.failure(e)
    }
}
