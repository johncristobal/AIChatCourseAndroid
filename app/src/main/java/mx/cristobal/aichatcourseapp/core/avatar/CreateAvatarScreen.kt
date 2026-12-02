package mx.cristobal.aichatcourseapp.core.avatar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.cristobal.aichatcourseapp.components.PrimaryButton
import mx.cristobal.aichatcourseapp.services.avatar.models.CharacterAction
import mx.cristobal.aichatcourseapp.services.avatar.models.CharacterLocation
import mx.cristobal.aichatcourseapp.services.avatar.models.CharacterOption
import mx.cristobal.aichatcourseapp.ui.theme.AIChatCourseAppTheme

@Composable
fun CreateAvatarScreen(
    modifier: Modifier = Modifier,
    onAvatarCreated: () -> Unit = {}
) {
    var avatarName by rememberSaveable { mutableStateOf("") }
    var selectedOption by rememberSaveable { mutableStateOf<CharacterOption?>(null) }
    var selectedAction by rememberSaveable { mutableStateOf<CharacterAction?>(null) }
    var selectedLocation by rememberSaveable { mutableStateOf<CharacterLocation?>(null) }

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Create avatar",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Name your avatar",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = avatarName,
            onValueChange = { avatarName = it },
            placeholder = { Text("Player 1") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Text(
            text = "Attributes",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // It's a...
        Text(
            text = "It's a...",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            items(CharacterOption.entries) { option ->
                FilterChip(
                    selected = selectedOption == option,
                    onClick = { selectedOption = option },
                    label = { Text(option.name.lowercase().replaceFirstChar { it.uppercase() }) }
                )
            }
        }

        // Doing...
        Text(
            text = "Doing...",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            items(CharacterAction.entries) { action ->
                FilterChip(
                    selected = selectedAction == action,
                    onClick = { selectedAction = action },
                    label = { Text(action.name.lowercase().replaceFirstChar { it.uppercase() }) }
                )
            }
        }

        // Living in...
        Text(
            text = "Living in...",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            items(CharacterLocation.entries) { location ->
                FilterChip(
                    selected = selectedLocation == location,
                    onClick = { selectedLocation = location },
                    label = { Text(location.name.lowercase().replaceFirstChar { it.uppercase() }) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        PrimaryButton(
            text = "Generate image",
            onClick = {
                // Handle image generation logic
            },
            modifier = Modifier.padding(bottom = 12.dp)
        )

        PrimaryButton(
            text = "Finish",
            onClick = {
                // Handle finish/save logic
                onAvatarCreated()
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CreateAvatarScreenPreview() {
    AIChatCourseAppTheme {
        CreateAvatarScreen()
    }
}
