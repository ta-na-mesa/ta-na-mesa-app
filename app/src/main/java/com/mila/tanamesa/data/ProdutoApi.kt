package com.mila.tanamesa.data

import retrofit2.http.GET

interface ProdutoApi {
    @GET("produtos/v1/categorias/d7b70f94-f1c3-4a56-9beb-560d0cff0d13")
    suspend fun listarProdutos(): ProdutoResponse
}
