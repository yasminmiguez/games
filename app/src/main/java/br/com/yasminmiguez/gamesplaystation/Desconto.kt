package br.com.yasminmiguez.gamesplaystation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.yasminmiguez.gamesplaystation.R

@Composable
fun DiscountSection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
         // shape = RoundedCornerShape(12.dp),
        //elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FE))
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier.padding(12.dp)
        ) {
            // 🖼️ Imagem ilustrativa (coloque qualquer imagem do drawable)
            Image(
                painter = painterResource(id = R.drawable.desconto), // precisa ter no drawable
                contentDescription = "Imagem de descontos",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            )

            // 🏷️ Título
            Text(
                text = "Os melhores descontos",
                fontSize = 20.sp,

                color = Color.Black,
                textAlign = TextAlign.Left
            )

            // 📝 Subtítulo
            Text(
                text = "Aproveite as ofertas exclusivas disponíveis por tempo limitado!",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Left
            )

            // 🔘 Botão
            Button(
                onClick = { /* vou deixar sem uma acao pq estou focando apenas no layout*/ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0070D1) // azul PS
                ),
                shape = RoundedCornerShape(15.dp),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text(
                    text = "Poupe já",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
