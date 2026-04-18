package com.example.hamburgueriaz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hamburgueriaz.ui.theme.HamburgueriaZTheme
import kotlin.math.max

private const val PRECO_BASE_HAMBURGUER = 18.0
private const val PRECO_BACON = 2.5
private const val PRECO_QUEIJO = 2.0
private const val PRECO_ONION_RINGS = 3.0

private val PretoFundo = Color(0xFF0D0D0D)
private val PretoSecundario = Color(0xFF1A1A1A)
private val VermelhoPrincipal = Color(0xFFD50000)
private val VermelhoEscuro = Color(0xFF8B0000)

// Estilo de texto padrão para títulos e seções
fun estiloTextoSecao(color: Color = Color.White) =
    androidx.compose.ui.text.TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        color = color
    )

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HamburgueriaZTheme {
                PedidoScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidoScreen(modifier: Modifier = Modifier) {
    var nome by remember { mutableStateOf("") }

    var baconSelecionado by remember { mutableStateOf(false) }
    var queijoSelecionado by remember { mutableStateOf(false) }
    var onionSelecionado by remember { mutableStateOf(false) }

    var quantidade by remember { mutableIntStateOf(0) }

    val precoAdicionais =
        (if (baconSelecionado) PRECO_BACON else 0.0) +
                (if (queijoSelecionado) PRECO_QUEIJO else 0.0) +
                (if (onionSelecionado) PRECO_ONION_RINGS else 0.0)

    val precoUnitario = PRECO_BASE_HAMBURGUER + precoAdicionais
    val total = precoUnitario * quantidade

    val gradiente = Brush.verticalGradient(
        colors = listOf(
            PretoFundo,
            PretoSecundario,
            VermelhoEscuro.copy(alpha = 0.35f)
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "HamburgueriaZ",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(gradiente)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            // Header com imagem de fundo
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(VermelhoPrincipal, VermelhoEscuro)
                        )
                    )
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🍔 HAMBURGUERIA Z 🍔",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top
            ) {
            Text(
                text = "MONTE SEU PEDIDO",
                style = estiloTextoSecao(),
                modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
            )
            Text(
                text = "Escolha seus adicionais e a quantidade.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFFFCDD2)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF121212))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = nome,
                        onValueChange = { nome = it },
                        label = { Text("Nome do cliente", color = Color.White) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = androidx.compose.material3.LocalTextStyle.current.copy(color = Color.White)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Adicionais",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )

                    OpcaoAdicional(
                        nome = "Bacon (+R$ %.2f)".format(PRECO_BACON),
                        checked = baconSelecionado,
                        onCheckedChange = { baconSelecionado = it }
                    )
                    OpcaoAdicional(
                        nome = "Queijo (+R$ %.2f)".format(PRECO_QUEIJO),
                        checked = queijoSelecionado,
                        onCheckedChange = { queijoSelecionado = it }
                    )
                    OpcaoAdicional(
                        nome = "Onion Rings (+R$ %.2f)".format(PRECO_ONION_RINGS),
                        checked = onionSelecionado,
                        onCheckedChange = { onionSelecionado = it }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "QUANTIDADE",
                        style = estiloTextoSecao(),
                        modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        ElevatedButton(
                            onClick = { quantidade = max(0, quantidade - 1) },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                            modifier = Modifier.size(44.dp),
                            colors = ButtonDefaults.elevatedButtonColors(
                                containerColor = Color.Black,
                                contentColor = Color.White
                            )
                        ) {
                            Text("-", style = MaterialTheme.typography.titleLarge, color = Color.White)
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            tonalElevation = 2.dp,
                            color = Color.Black
                        ) {
                            Text(
                                text = quantidade.toString(),
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        ElevatedButton(
                            onClick = { quantidade++ },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                            modifier = Modifier.size(44.dp),
                            colors = ButtonDefaults.elevatedButtonColors(
                                containerColor = Color.Black,
                                contentColor = Color.White
                            )
                        ) {
                            Text("+", style = MaterialTheme.typography.titleLarge, color = Color.White)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = Color(0xFF424242))
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "RESUMO",
                        style = estiloTextoSecao(),
                        modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
                    )
                    Text(
                        text = "Preço unitário: R$ %.2f".format(precoUnitario),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFFFCDD2)
                    )
                    Text(
                        text = "Total: R$ %.2f".format(total),
                        style = estiloTextoSecao(color = VermelhoPrincipal)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { /* próxima etapa */ },
                        enabled = quantidade > 0 && nome.isNotBlank(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VermelhoPrincipal,
                            contentColor = Color.White,
                            disabledContainerColor = Color(0xFF4A4A4A),
                            disabledContentColor = Color(0xFFBDBDBD)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("FAZER PEDIDO")
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun OpcaoAdicional(
    nome: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = VermelhoPrincipal,
                uncheckedColor = Color(0xFFBDBDBD),
                checkmarkColor = Color.White
            )
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = nome,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PedidoScreenPreview() {
    HamburgueriaZTheme {
        PedidoScreen()
    }
}
