import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mbakgun.butterfly.effect.game.GameEngine
import com.mbakgun.butterfly.effect.model.GameState
import com.mbakgun.butterfly.effect.resources.Res
import com.mbakgun.butterfly.effect.resources.teaser
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource

@Composable
fun MainMenuScreen(
    gameState: GameState,
    gameEngine: GameEngine,
    onGitHubButtonClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            modifier = Modifier.fillMaxSize().graphicsLayer {
                scaleX = -1f
            },
            contentScale = ContentScale.FillWidth,
            painter = painterResource(Res.drawable.teaser),
            contentDescription = null
        )

        if (!gameState.storyTold) {
            var showDialog by remember { mutableStateOf(true) }
            var isTextFullyLoaded by remember { mutableStateOf(false) }

            if (showDialog) {
                Dialog(
                    onDismissRequest = {
                        if (isTextFullyLoaded) {
                            showDialog = false
                            gameState.storyTold = true
                        }
                    },
                    properties = DialogProperties(
                        dismissOnBackPress = false,
                        dismissOnClickOutside = false
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 120.dp)
                                .padding(16.dp),
                            shape = MaterialTheme.shapes.large,
                            color = Color.White
                        ) {
                            Box(
                                modifier = Modifier.padding(
                                    start = 24.dp,
                                    top = 24.dp,
                                    end = 40.dp,
                                    bottom = 24.dp
                                )
                            ) {
                                val storyText = remember {
                                    buildAnnotatedString {
                                        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                            append("Welcome to IIT Roorkee Butterfly Effect!\n\n")
                                        }
                                        append("You are a student at IIT Roorkee...\n")
                                        append("Will you attend class? Join a club? Study for exams?\n")
                                        append("Your choices will shape your IITR journey!\n\n")
                                        append("Press SPACE to begin your adventure!")
                                    }
                                }

                                var visibleLength by remember { mutableStateOf(0) }

                                LaunchedEffect(Unit) {
                                    while (visibleLength < storyText.length) {
                                        visibleLength++
                                        delay(25)
                                    }
                                    isTextFullyLoaded = true
                                }

                                Text(
                                    text = storyText.subSequence(0, visibleLength),
                                    style = MaterialTheme.typography.bodyLarge,
                                    textAlign = TextAlign.Left,
                                    color = Color.Black
                                )
                            }
                        }

                        if (isTextFullyLoaded) {
                            IconButton(
                                onClick = {
                                    showDialog = false
                                    gameState.storyTold = true
                                },
                                modifier = Modifier
                                    .padding(end = 24.dp, top = 24.dp)
                                    .align(Alignment.TopEnd)
                                    .background(
                                        Color.Black.copy(alpha = 0.6f),
                                        shape = RoundedCornerShape(50)
                                    )
                                    .size(36.dp)
                            ) {
                                Icon(
                                    modifier = Modifier.size(16.dp),
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }


        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                modifier = Modifier.padding(top = 12.dp),
                text = "Butterfly Effect",
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(Modifier.weight(0.5f))

            BoxWithConstraints(
                modifier = Modifier.fillMaxWidth()
            ) {
                val screenWidth = maxWidth
                val horizontalPadding = screenWidth * 0.06f
                val spacing = screenWidth * 0.11f

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = horizontalPadding, bottom = 100.dp),
                    horizontalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            gameState.currentScreen = GameState.Screen.HappyEnd
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text("Take a Break", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                    }

                    Button(
                        onClick = gameEngine::startGame,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                    ) {
                        Text(
                            "Keep Studying",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}
