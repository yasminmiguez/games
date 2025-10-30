package br.com.yasminmiguez.gamesplaystation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
fun MelhoresJogosSection() {
    // Lista de pares (ID do recurso de imagem, Título do jogo)
    val jogos = listOf(
        R.drawable.jogo1 to "Jogo 1",
        R.drawable.jogo2 to "Jogo 2",
        R.drawable.jogo3 to "Jogo 3",
        R.drawable.jogo4 to "Jogo 4"
        // Adicione mais jogos conforme necessário
    )

    Column(modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)) {
        Text(
            text = "Melhores jogos",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )

        LazyRow(
            // Espaço entre os itens da lista
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            // Padding horizontal para que o primeiro e último item não fiquem colados
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(jogos) { (imagemId, titulo) ->
                Column(
                    horizontalAlignment = Alignment.Start,
                    // Define a largura de cada item da lista (ajuste se necessário)
                    modifier = Modifier.width(100.dp)
                ) {
                    Image(
                        painter = painterResource(id = imagemId),
                        contentDescription = titulo,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            // Proporção de imagem mais alta que larga (similar a capas de jogos)
                            .aspectRatio(3f/4f)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                    )
                    Text(
                        text = titulo,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}