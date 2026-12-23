package com.bieldevelopuer.ffpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF070B16)
private val Panel = Color(0xFF101A2D)
private val Neon = Color(0xFF20C8FF)
private val Muted = Color(0xFF9DB2CC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PanelScreen() }
    }
}

@Composable
fun PanelScreen() {
    var sensitivity by remember { mutableFloatStateOf(75f) }
    var training by remember { mutableStateOf(false) }
    var showDemo by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Neon,
        background = Bg,
        surface = Panel,
        onBackground = Color.White,
        onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("FF PRO PANEL", color = Neon, fontSize = 27.sp, fontWeight = FontWeight.Black)
                    Text("BLUE NEON  •  ANDROID TRAINING TOOLS", color = Muted, fontSize = 11.sp)
                }
                CardBlock("CENTRAL DE TREINO", "Ferramentas independentes para praticar.") {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Modo treino de mira", fontWeight = FontWeight.SemiBold)
                            Text("Ativa um exercício local de reflexo.", color = Muted, fontSize = 12.sp)
                        }
                        Switch(checked = training, onCheckedChange = { training = it })
                    }
                    if (training) {
                        Text("TREINO ATIVO", color = Neon, fontWeight = FontWeight.Bold)
                        Text("Toque nos alvos fictícios para praticar sua reação.", color = Muted, fontSize = 12.sp)
                        TargetPractice()
                    }
                }
                CardBlock("SIMULADOR ESP", "Demonstração visual com alvos gerados no próprio app.") {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Exibir alvos fictícios", Modifier.weight(1f))
                        Switch(checked = showDemo, onCheckedChange = { showDemo = it })
                    }
                    if (showDemo) FakeRadar()
                }
                CardBlock("SENSIBILIDADE", "Anote e ajuste suas preferências manualmente.") {
                    Text("Sensibilidade geral: ${sensitivity.toInt()}%", color = Neon, fontWeight = FontWeight.Bold)
                    Slider(value = sensitivity, onValueChange = { sensitivity = it }, valueRange = 0f..100f)
                }
                CardBlock("DESEMPENHO ANDROID", "Dicas seguras para estabilidade e FPS.") {
                    Tip("Feche apps em segundo plano antes de jogar.")
                    Tip("Ative o modo de desempenho do aparelho, se disponível.")
                    Tip("Mantenha o Android e o jogo atualizados.")
                    Tip("Evite jogar enquanto o aparelho estiver superaquecido.")
                }
                Text("Aviso: app independente de treino. Não interage com o Free Fire nem oferece vantagem em partidas.", color = Muted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun CardBlock(title: String, subtitle: String, content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, color = Neon, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(subtitle, color = Muted, fontSize = 12.sp)
            content()
        }
    }
}

@Composable
private fun Tip(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("✦", color = Neon)
        Text(text, color = Color.White, fontSize = 13.sp)
    }
}

@Composable
private fun TargetPractice() {
    var hits by remember { mutableIntStateOf(0) }
    Box(Modifier.fillMaxWidth().height(150.dp).background(Color(0xFF081222), RoundedCornerShape(14.dp))) {
        Text("ALVOS: $hits", Modifier.align(Alignment.TopStart).padding(10.dp), color = Neon, fontSize = 12.sp)
        Button(onClick = { hits++ }, modifier = Modifier.align(Alignment.Center), colors = ButtonDefaults.buttonColors(containerColor = Neon)) {
            Text("TOCAR NO ALVO", color = Bg, fontWeight = FontWeight.Bold)
        }
        Text("Toques registrados: $hits", Modifier.align(Alignment.BottomCenter).padding(8.dp), color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun FakeRadar() {
    Canvas(Modifier.fillMaxWidth().height(150.dp).background(Color(0xFF081222), RoundedCornerShape(14.dp))) {
        val center = Offset(size.width / 2, size.height / 2)
        drawCircle(Neon.copy(alpha = .45f), radius = size.height * .42f, center = center, style = androidx.compose.ui.graphics.drawscope.Stroke(2.dp.toPx()))
        drawCircle(Neon.copy(alpha = .25f), radius = size.height * .25f, center = center, style = androidx.compose.ui.graphics.drawscope.Stroke(1.dp.toPx()))
        listOf(Offset(.25f, .35f), Offset(.7f, .25f), Offset(.62f, .72f)).forEach {
            drawCircle(Color(0xFFFF5577), radius = 6.dp.toPx(), center = Offset(size.width * it.x, size.height * it.y))
        }
    }
}
