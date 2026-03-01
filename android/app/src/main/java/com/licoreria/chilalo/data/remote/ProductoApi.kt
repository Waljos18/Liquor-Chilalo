package com.licoreria.chilalo.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface ProductoApi {

    @GET("productos")
    suspend fun getProductos(
        @Query("search") search: String? = null,
        @Query("categoriaId") categoriaId: Long? = null,
        @Query("activo") activo: Boolean? = null,
        @Query("stockBajo") stockBajo: Boolean? = null,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): ApiResponse<PagedData<ProductoDto>>

    @GET("productos/buscar")
    suspend fun buscarProductos(
        @Query("q") query: String
    ): ApiResponse<List<ProductoDto>>
}
