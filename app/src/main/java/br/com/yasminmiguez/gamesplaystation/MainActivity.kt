package br.com.yasminmiguez.gamesplaystation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import br.com.yasminmiguez.gamesplaystation.ui.components.DiscountSection // Mantenho sua importação, se ela for usada
import br.com.yasminmiguez.gamesplaystation.ui.theme.GamesPlaystationTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GamesPlaystationTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    // 🔹 O CONTAINER PRINCIPAL É O ÚNICO QUE ROLA.
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .statusBarsPadding()
                            .verticalScroll(rememberScrollState()) // AQUI ESTÁ A ROLAGEM PRINCIPAL
                    ) {
                        Header()
                        CategoryList()
                        DiscountSection()
                        NaModaSection() // Corrigido para não ter rolagem interna
                        MelhoresJogosSection() // Sua lista horizontal LazyRow que funciona
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScreen() {
    GamesPlaystationTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
        ) {
            Header()
            CategoryList()
            DiscountSection()
            NaModaSection()
            MelhoresJogosSection()
        }
    }
}