package br.com.yasminmiguez.gamesplaystation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
@Composable
fun NaModaSection() {
    val jogos = listOf(
        R.drawable.jogo1,
        R.drawable.jogo2,
        R.drawable.jogo3,
        R.drawable.jogo4,
        R.drawable.jogo5,
        R.drawable.jogo6,
        R.drawable.jogo7,
        R.drawable.jogo8,

    )

    // 🛑 CONTAINER EXTERNO: Usado apenas para ocupar a largura total e centralizar
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp), // Padding vertical aqui
        horizontalAlignment = Alignment.CenterHorizontally // ⭐️ CENTRALIZA o conteúdo (a grade)
    ) {

        // 1. Título
        Text(
            text = "Na moda",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(horizontal = 16.dp) // Adiciona o padding lateral no título
                .padding(bottom = 12.dp)
                .fillMaxWidth() // Garante que o título ocupe a largura total
        )

        // 2. GRID/COLUMN: Onde aplicamos a largura máxima
        Column(
            // ⭐️ AQUI LIMITAMOS A LARGURA MÁXIMA da grade (ex: 400.dp)
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 300.dp)
                // ⚠️ Se o Column pai já tem padding de 16.dp, adicione padding lateral aqui
                // apenas se quiser um espaçamento extra dentro da grade.
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // ... (o código do forEach/chunked permanece o mesmo) ...
            jogos.chunked(2).forEach { linha ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    linha.forEach { jogo ->
                        Image(
                            painter = painterResource(id = jogo),
                            contentDescription = null,
                            modifier = Modifier
                                .weight(1f) // Continua dividindo o espaço disponível igualmente
                                .height(120.dp)
                                .clip(RoundedCornerShape(10.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }

                    if (linha.size < 2) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}