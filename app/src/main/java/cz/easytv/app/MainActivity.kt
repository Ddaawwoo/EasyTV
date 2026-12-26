package cz.easytv.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF101114)
private val Panel = Color(0xFF1C1E22)
private val Accent = Color(0xFFB5D58B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EasyTVApp() }
    }
}

@Composable
fun EasyTVApp() {
    var selected by remember { mutableStateOf("Domů") }
    var notice by remember { mutableStateOf("Vítej v EasyTV. Přidej vlastní autorizovaný zdroj médií.") }
    val sections = listOf("Domů", "Živé TV", "Filmy", "Seriály", "Program EPG", "Oblíbené", "Vyhledávání", "Playlisty", "Nastavení")

    MaterialTheme(colorScheme = darkColorScheme(background = Bg, surface = Panel, primary = Accent, onBackground = Color.White, onSurface = Color.White)) {
        Row(Modifier.fillMaxSize().background(Bg).padding(24.dp), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            Column(Modifier.width(210.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("EasyTV", color = Color.White, fontSize = 30.sp)
                Text("TELEVIZE PO SVÉM", color = Accent, fontSize = 10.sp)
                Spacer(Modifier.height(18.dp))
                sections.forEach { item ->
                    var focused by remember { mutableStateOf(false) }
                    Row(Modifier.fillMaxWidth().background(if (selected == item || focused) Panel else Color.Transparent, RoundedCornerShape(10.dp)).onFocusChanged { focused = it.isFocused }.clickable { selected = item; notice = "Sekce: $item" }.focusable().padding(horizontal = 14.dp, vertical = 12.dp)) {
                        Text(item, color = if (selected == item) Accent else Color.White)
                    }
                }
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(18.dp)) {
                Text(selected, color = Color.White, fontSize = 28.sp)
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Váš obsah. Jedno místo.", color = Color.White, fontSize = 24.sp)
                        Text("EasyTV je připravené pro vlastní mediální knihovnu a autorizované streamy.", color = Color.LightGray)
                        Button(onClick = { selected = "Playlisty"; notice = "Správa zdrojů bude doplněna v další verzi." }) { Text("Spravovat zdroje") }
                    }
                }
                Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                    Column(Modifier.padding(20.dp)) {
                        Text("Stav aplikace", color = Accent)
                        Spacer(Modifier.height(6.dp))
                        Text(notice, color = Color.LightGray)
                    }
                }
                Text("Další krok: připojení vlastního serveru a katalogu.", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
