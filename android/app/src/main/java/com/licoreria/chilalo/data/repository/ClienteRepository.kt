package com.licoreria.chilalo.data.repository

import com.licoreria.chilalo.data.remote.ClienteApi
import com.licoreria.chilalo.data.remote.ClienteDto
import com.licoreria.chilalo.data.remote.PagedData
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ClienteRepository @Inject constructor(
    private val api: ClienteApi
) {
    suspend fun getClientes(
        search: String? = null,
        page: Int = 0,
        size: Int = 20
    ): Result<PagedData<ClienteDto>> = try {
        val resp = api.getClientes(search = search, page = page, size = size)
        if (resp.success && resp.data != null) Result.success(resp.data)
        else Result.failure(Exception(resp.error?.message ?: "Error al cargar clientes"))
    } catch (e: Exception) {
        Result.failure(e)
    }
}
