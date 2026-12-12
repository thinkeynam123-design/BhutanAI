package bt.bhutana.i

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF17233D)
private val Blue = Color(0xFF4263EB)
private val Pale = Color(0xFFF4F6FB)

data class ChatMessage(val text: String, val fromUser: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BhutanAiApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BhutanAiApp() {
    var language by remember { mutableStateOf("English") }
    var provider by remember { mutableStateOf("ChatGPT") }
    var input by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(listOf(
            ChatMessage("Kuzuzangpo! Welcome to Bhutan AI. How can I help you today?", false)
        ))
    }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue,
            onPrimary = Color.White,
            background = Pale,
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Pale,
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("Bhutan AI", color = Ink, fontWeight = FontWeight.Bold)
                            Text("Your intelligent Bhutanese assistant", fontSize = 11.sp, color = Color.Gray)
                        }
                    },
                    actions = {
                        IconButton(onClick = { messages = emptyList() }) {
                            Icon(Icons.Default.Add, contentDescription = "New chat", tint = Ink)
                        }
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Ink)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            },
            bottomBar = {
                Surface(color = Color.White, shadowElevation = 8.dp) {
                    Column(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ChoiceChip(language, listOf("English", "རྫོང་ཁ")) {
                                language = it
                            }
                            ChoiceChip(provider, listOf("ChatGPT", "Gemini")) {
                                provider = it
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = input,
                                onValueChange = { input = it },
                                modifier = Modifier.weight(1f),
                                placeholder = { Text(if (language == "English") "Ask Bhutan AI..." else "དྲི་བ་འདིར་འབྲི...") },
                                shape = RoundedCornerShape(24.dp),
                                maxLines = 4
                            )
                            Spacer(Modifier.width(6.dp))
                            IconButton(onClick = { /* Voice input will be connected in a later stage. */ }) {
                                Icon(Icons.Default.Mic, contentDescription = "Voice input", tint = Blue)
                            }
                            IconButton(
                                onClick = {
                                    val question = input.trim()
                                    if (question.isNotEmpty()) {
                                        messages = messages + ChatMessage(question, true) +
                                            ChatMessage(
                                                "Demo mode: your message is ready. Connect the secure Bhutan AI backend to receive a live $provider answer.",
                                                false
                                            )
                                        input = ""
                                    }
                                },
                                modifier = Modifier.background(Blue, CircleShape)
                            ) {
                                Icon(Icons.Default.ArrowUpward, contentDescription = "Send", tint = Color.White)
                            }
                        }
                    }
                }
            }
        ) { padding ->
            if (messages.isEmpty()) {
                Column(
                    Modifier.fillMaxSize().padding(padding).padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🇧🇹", fontSize = 48.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("What can I help you with?", color = Ink, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                    Text("Ask in English or Dzongkha.", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 14.dp),
                    contentPadding = PaddingValues(vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(messages) { message ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start
                        ) {
                            Surface(
                                color = if (message.fromUser) Blue else Color.White,
                                shape = RoundedCornerShape(18.dp),
                                shadowElevation = 1.dp,
                                modifier = Modifier.widthIn(max = 310.dp)
                            ) {
                                Text(
                                    message.text,
                                    modifier = Modifier.padding(14.dp),
                                    color = if (message.fromUser) Color.White else Ink,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChoiceChip(selected: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        AssistChip(
            onClick = { expanded = true },
            label = { Text(selected) },
            colors = AssistChipDefaults.assistChipColors(
                containerColor = Color(0xFFEEF1FF),
                labelColor = Ink
            )
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = { onSelect(option); expanded = false }
                )
            }
        }
    }
}
