package com.mila.tanamesa.data

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProdutoViewModel : ViewModel() {

    private val _produtos = mutableStateOf<List<ProdutoResponse.Categoria>>(emptyList())
    val produtos = _produtos

    init {
        carregarProdutos()
    }

    private fun carregarProdutos() {
        viewModelScope.launch {
            try {
                _produtos.value = RetrofitClient.api.listarProdutos().categorias
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}