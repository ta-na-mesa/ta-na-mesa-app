package com.mila.tanamesa.data

import java.math.BigDecimal
import java.util.UUID

data class ProdutoResponse(
    val categorias: List<Categoria>
) {
    data class Categoria(
        val nome: String,
        val descricao: String?,
        val produtos: List<ProdutoListagem> = emptyList(),
    )

    data class ProdutoListagem(
        val id: UUID,
        val nome: String,
        val descricao: String?,
        val valor: BigDecimal,
        val miniatura: String,
    )
}