package mx.cristobal.aichatcourseapp.core.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SettingsBackground = Color(0xFFF2F2F7)
private val SectionText = Color(0xFF88888D)
private val LinkBlue = Color(0xFF007AFF)
private val DeleteRed = Color(0xFFFF3B30)
private val DividerColor = Color(0xFFD9D9DE)

@Composable
fun SettingsScreen() {
    var showSubscription by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SettingsBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 28.dp, bottom = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Settings",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
            }

            // ACCOUNT
            SettingsSection(title = "Account") {
                SettingsRow(
                    title = "Sign out"
                )

                SettingsDivider()

                SettingsRow(
                    title = "Delete account",
                    color = DeleteRed
                )
            }

            // PURCHASES
            SettingsSection(title = "Purchases") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(76.dp)
                        .padding(horizontal = 32.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Account status PREMIUM",
                        color = Color.Black,
                        fontSize = 17.sp,
                        modifier = Modifier.weight(1f)
                    )

                    Button(
                        onClick = {},
                        contentPadding = PaddingValues(
                            horizontal = 10.dp,
                            vertical = 0.dp
                        ),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LinkBlue
                        )
                    ) {
                        Text(
                            "Manage",
                            fontSize = 15.sp
                        )
                    }
                }
            }

            // APPLICATION
            SettingsSection(title = "Application") {
                SettingsRow(
                    title = "Rate us on the app store",
                    color = LinkBlue
                )

                SettingsDivider()

                SettingsRow(
                    title = "Version",
                    trailing = "1.0",
                    trailingColor = SectionText
                )

                SettingsDivider()

                SettingsRow(
                    title = "Build Number",
                    trailing = "1",
                    trailingColor = SectionText
                )

                SettingsDivider()

                SettingsRow(
                    title = "Contact us",
                    color = LinkBlue
                )
            }

            // PAYMENT
            SettingsSection(title = "Payment") {
                Spacer(modifier = Modifier.height(16.dp))
            }

            Spacer(modifier = Modifier.height(400.dp))
        }

        // Subscription overlay
//        if (showSubscription) {
//            SubscriptionUnavailable(
//                onClose = { showSubscription = false },
//                modifier = Modifier.align(Alignment.BottomCenter)
//            )
//        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp)
    ) {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = SectionText,
            modifier = Modifier.padding(
                start = 32.dp,
                bottom = 20.dp
            )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(32.dp)
                ),
            content = content
        )
    }
}

@Composable
private fun SettingsRow(
    title: String,
    color: Color = Color.Black,
    trailing: String? = null,
    trailingColor: Color = SectionText
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(76.dp)
            .padding(horizontal = 32.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = color,
            fontSize = 17.sp,
            modifier = Modifier.weight(1f)
        )

        if (trailing != null) {
            Text(
                text = trailing,
                color = trailingColor,
                fontSize = 17.sp
            )
        }
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 32.dp),
        thickness = 1.dp,
        color = DividerColor
    )
}

@Composable
private fun SubscriptionUnavailable(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(460.dp)
            .background(
                Color.White,
                RoundedCornerShape(
                    topStart = 56.dp,
                    topEnd = 56.dp
                )
            )
    ) {
        // Close button
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 32.dp, end = 28.dp)
                .size(80.dp),
            shape = RoundedCornerShape(50),
            color = Color.White,
            shadowElevation = 2.dp,
            onClick = onClose
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "×",
                    fontSize = 46.sp,
                    fontWeight = FontWeight.Light,
                    color = Color.Black
                )
            }
        }

        // Modal content
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            Text(
                text = "Subscription Unavailable",
                fontSize = 25.sp,
                color = Color.Black,
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "The subscription is unavailable in the",
                fontSize = 17.sp,
                color = SectionText
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    SettingsScreen()
}