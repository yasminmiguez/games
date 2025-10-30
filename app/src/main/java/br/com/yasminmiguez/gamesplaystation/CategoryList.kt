package br.com.yasminmiguez.gamesplaystation

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoryList() {
    val categorias = listOf("Novidades", "Coleções", "Ofertas", "Mais vendidos", "Em breve", "Favoritos")

    Row(
        modifier = Modifier
            .horizontalScroll(rememberScrollState())
            .padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
            .background(Color.White),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        categorias.forEach { categoria ->
            Text(
                text = categoria,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}
