package pe.edu.idat.dsi.ec03_genshin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState

import pe.edu.idat.dsi.ec03_genshin.ui.theme.EC03GenshinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EC03GenshinTheme {
                GenshinScreen()
            }
        }
    }
}

@Composable
fun GenshinScreen(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadCharacter("albedo")
    }

    Scaffold { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            when (val state = uiState) {
                is MainViewModel.UiState.Loading -> {
                    Text("Cargando personaje…")
                }

                is MainViewModel.UiState.Error -> {
                    Text("Error: ${state.message}")
                }

                is MainViewModel.UiState.Success -> {
                    val c = state.character

                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.Start,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(text = c.name, style = MaterialTheme.typography.headlineMedium)
                        Text("Título: ${c.title}")
                        Text("Visión: ${c.vision}")
                        Text("Arma: ${c.weapon}")
                        Text("Nación: ${c.nation}")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGenshin() {
    EC03GenshinTheme {
        Text("Vista previa")
    }
}
