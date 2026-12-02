package mx.cristobal.aichatcourseapp.core.chats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

// ---------- Colors ----------
private val Coral = Color(0xFFEB635C)
private val BotBubble = Color(0xFFF0F0F5)
private val BottomArea = Color(0xFFF2F2F7)
private val NavSelectedBg = Color(0xFFE6E6EA)
private val HintGray = Color(0xFFAAAAAF)

// ---------- Model ----------
data class ChatMessage(val id: Long, val text: String, val fromUser: Boolean)

enum class NavTab(val label: String) { Explore("Explore"), Chats("Chats"), Profile("Profile") }

// ---------- Screen ----------
@Composable
fun ChatDetailScreen(
    chatId: String = "1",
    characterName: String = "Jony",
    initialMessages: List<ChatMessage> = sampleMessages,
    onBack: () -> Unit = {},
    onMore: () -> Unit = {},
    onSend: (String) -> Unit = {},
) {
    val messages = remember { mutableStateListOf<ChatMessage>().apply { addAll(initialMessages) } }
    var input by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf(NavTab.Chats) }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        ChatTopBar(characterName, onBack, onMore)

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            items(messages, key = { it.id }) { msg ->
                if (msg.fromUser) UserBubble(msg.text) else BotMessage(msg.text)
            }
        }

        // Bottom section: input + nav
        Column(
            Modifier
                .fillMaxWidth()
                .background(BottomArea)
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            MessageInput(
                value = input,
                onValueChange = { input = it },
                onSend = {
                    val text = input.trim()
                    if (text.isNotEmpty()) {
                        messages += ChatMessage(System.nanoTime(), text, fromUser = true)
                        onSend(text)
                        input = ""
                        scope.launch { listState.animateScrollToItem(messages.lastIndex) }
                    }
                },
            )
            Spacer(Modifier.height(12.dp))
            BottomNav(selectedTab) { selectedTab = it }
        }
    }
}

// ---------- Top bar ----------
@Composable
private fun ChatTopBar(title: String, onBack: () -> Unit, onMore: () -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        RoundIconButton(Icons.AutoMirrored.Filled.ArrowBackIos, "Back", onBack, Modifier.align(Alignment.CenterStart))
        Text(
            text = title,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.align(Alignment.Center),
        )
        RoundIconButton(Icons.Filled.MoreHoriz, "More", onMore, Modifier.align(Alignment.CenterEnd))
    }
}

@Composable
private fun RoundIconButton(icon: ImageVector, desc: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 6.dp,
        modifier = modifier.size(56.dp),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = desc, tint = Color.Black, modifier = Modifier.size(24.dp))
        }
    }
}

// ---------- Messages ----------
@Composable
private fun UserBubble(text: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 18.sp,
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Coral)
                .padding(horizontal = 24.dp, vertical = 12.dp),
        )
    }
}

@Composable
private fun BotMessage(text: String) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        BotAvatar(Modifier.padding(top = 20.dp))
        Spacer(Modifier.width(12.dp))
        Text(
            text = text,
            color = Color.Black,
            fontSize = 18.sp,
            lineHeight = 24.sp,
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(BotBubble)
                .padding(horizontal = 20.dp, vertical = 16.dp),
        )
    }
}

/** Tilted rounded-rectangle "eraser" avatar from the screenshot. Swap for an image if you have one. */
@Composable
private fun BotAvatar(modifier: Modifier = Modifier) {
    Box(modifier.size(48.dp), contentAlignment = Alignment.Center) {
        Box(
            Modifier
                .size(width = 22.dp, height = 44.dp)
                .rotate(45f)
                .border(4.dp, Color.Black, RoundedCornerShape(6.dp))
        ) {
            // divider line near the bottom of the eraser
            Box(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 12.dp)
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(Color.Black)
            )
        }
    }
}

// ---------- Input ----------
@Composable
private fun MessageInput(value: String, onValueChange: (String) -> Unit, onSend: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .background(Color.White)
            .border(1.dp, Color(0xFFDDDDE2), RoundedCornerShape(50))
            .padding(start = 20.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.weight(1f)) {
            if (value.isEmpty()) Text("Say something...", color = HintGray, fontSize = 18.sp)
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = TextStyle(fontSize = 18.sp, color = Color.Black),
                maxLines = 4,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        Spacer(Modifier.width(8.dp))
        Box(
            Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(Coral)
                .clickable(onClick = onSend),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.ArrowUpward, "Send", tint = Color.White, modifier = Modifier.size(26.dp))
        }
    }
}

// ---------- Bottom nav ----------
@Composable
private fun BottomNav(selected: NavTab, onSelect: (NavTab) -> Unit) {
    Surface(
        shape = RoundedCornerShape(36.dp),
        color = Color(0xFFFAFAFC),
        shadowElevation = 2.dp,
    ) {
        Row(Modifier.padding(6.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            NavTab.entries.forEach { tab ->
                val isSelected = tab == selected
                val tint = if (isSelected) Coral else Color.Black
                Column(
                    Modifier
                        .width(96.dp)
                        .clip(RoundedCornerShape(30.dp))
                        .background(if (isSelected) NavSelectedBg else Color.Transparent)
                        .clickable { onSelect(tab) }
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    when (tab) {
                        NavTab.Explore -> EyesIcon(tint, Modifier.size(width = 32.dp, height = 26.dp))
                        NavTab.Chats -> Icon(Icons.Filled.Forum, null, tint = tint, modifier = Modifier.size(28.dp))
                        NavTab.Profile -> Icon(Icons.Filled.Person, null, tint = tint, modifier = Modifier.size(28.dp))
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(tab.label, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = tint)
                }
            }
        }
    }
}

/** The 👀-style "Explore" icon: two outlined ovals with pupils looking left. */
@Composable
private fun EyesIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val eyeW = size.width * 0.46f
        val eyeH = size.height
        val stroke = size.width * 0.07f
        listOf(0f, size.width - eyeW).forEach { left ->
            drawOval(
                color = color,
                topLeft = Offset(left + stroke / 2, stroke / 2),
                size = androidx.compose.ui.geometry.Size(eyeW - stroke, eyeH - stroke),
                style = Stroke(stroke),
            )
            drawCircle(
                color = color,
                radius = eyeW * 0.2f,
                center = Offset(left + eyeW * 0.35f, eyeH * 0.6f),
            )
        }
    }
}

// ---------- Sample data & preview ----------
private val sampleMessages = listOf(
    ChatMessage(1, "Hi again", true),
    ChatMessage(2, "Guhjh", true),
    ChatMessage(3, "The one", true),
    ChatMessage(
        4,
        "*tail wagging enthusiastically, I bounce up excitedly*\n\n" +
                "Hey hey! What's happening? You seem super pumped! *ears perk up, ready for action*\n\n" +
                "Let's do this! You wanna go for a run through the trees or maybe chase some critters? " +
                "*paws get a little antsy, tail wagging even faster*\n\n" +
                "I'm ready anytime! Just say the word and we'll be off in a flash! 🐾💨",
        false,
    ),
)

@Preview(showBackground = true, widthDp = 400, heightDp = 860)
@Composable
private fun ChatScreenPreview() {
    MaterialTheme {
        ChatDetailScreen()
    }
}