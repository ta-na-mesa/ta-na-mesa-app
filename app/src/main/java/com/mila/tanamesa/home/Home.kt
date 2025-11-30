package com.mila.tanamesa.home

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mila.tanamesa.data.ProdutoResponse
import com.mila.tanamesa.data.ProdutoViewModel
import com.mila.tanamesa.ui.theme.Botoes
import com.mila.tanamesa.ui.theme.Branco
import com.mila.tanamesa.ui.theme.Pink40
import com.mila.tanamesa.ui.theme.Pink80
import com.mila.tanamesa.ui.theme.Texto
import java.math.BigDecimal


fun base64ToImageBitmap(imageBytes: ByteArray): ImageBitmap? {
    return try {
        val bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
        bitmap?.asImageBitmap()
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

@Composable
fun Base64Image(
    base64: ByteArray,
    modifier: Modifier = Modifier,
    contentDescription: String,
    contentScale: ContentScale
) {
    val imageBitmap = remember(base64) {
        base64ToImageBitmap(base64)
    }

    if (imageBitmap != null) {
        Image(
            bitmap = imageBitmap,
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale
        )
    } else {
        Text("Imagem inválida")
    }
}
@Composable
fun ProdutoLista(viewModel: ProdutoViewModel = viewModel()){
    val produtos = viewModel.produtos.value.map { it.produtos }.flatten()
    LazyColumn {
        items(produtos) { produto ->
            ProdutoCard(
                name = produto.nome,
                description = produto.descricao,
                price = produto.valor,
                image = java.util.Base64.getDecoder().decode(produto.miniatura.toByteArray())

            ) {}
        }
    }

}

@Composable
fun ProdutoCard(
    name: String,
    description: String?,
    price: BigDecimal,
    image: ByteArray,
    onAddClick: () -> Unit = {},
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Base64Image(
                base64 = image,
                contentDescription = name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(24.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = description ?: "",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = price.toString(),
                    fontSize = 18.sp,
                    color = Branco,
                    fontWeight = FontWeight.Medium
                )
            }

            Button(
                onClick = onAddClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonColors(Botoes, Texto, Pink80, Pink40)

            ) {
                Text("Adicionar")
            }
        }
    }
}

@Composable
fun TextoEntrada(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                "Seu Zé Lanches",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp),
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                "Maringa - PR",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(8.dp)
            )
            Text(
                "Loja Aberta",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(8.dp),
                color = Color(0xff70E072)
            )
        }

            Text(
                "Promoçoes",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(8.dp)
            )


    }
}
@Composable
fun HomeScreen() {


    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            TextoEntrada()
            ProdutoLista()

        }
    }

}