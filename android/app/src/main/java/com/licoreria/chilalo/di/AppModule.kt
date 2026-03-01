package com.licoreria.chilalo.di

import com.licoreria.chilalo.data.remote.ClienteApi
import com.licoreria.chilalo.data.remote.DashboardApi
import com.licoreria.chilalo.data.remote.InventarioApi
import com.licoreria.chilalo.data.remote.ProductoApi
import com.licoreria.chilalo.data.remote.VentaApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideProductoApi(retrofit: Retrofit): ProductoApi =
        retrofit.create(ProductoApi::class.java)

    @Provides
    @Singleton
    fun provideVentaApi(retrofit: Retrofit): VentaApi =
        retrofit.create(VentaApi::class.java)

    @Provides
    @Singleton
    fun provideClienteApi(retrofit: Retrofit): ClienteApi =
        retrofit.create(ClienteApi::class.java)

    @Provides
    @Singleton
    fun provideInventarioApi(retrofit: Retrofit): InventarioApi =
        retrofit.create(InventarioApi::class.java)

    @Provides
    @Singleton
    fun provideDashboardApi(retrofit: Retrofit): DashboardApi =
        retrofit.create(DashboardApi::class.java)
}
