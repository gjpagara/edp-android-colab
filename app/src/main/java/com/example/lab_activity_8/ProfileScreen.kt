package com.example.lab_activity_8

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProfileForm(state: ProfileUiState, viewModel: ProfileViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "My Profile",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold
        )
        
        HorizontalDivider(modifier = Modifier.padding(bottom = 8.dp))

        OutlinedTextField(
            value = state.name,
            onValueChange = { viewModel.onNameChange(it) },
            label = { Text("Full name") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.email,
            onValueChange = { viewModel.onEmailChange(it) },
            label = { Text("Email address") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.contactNumber,
            onValueChange = { viewModel.onContactChange(it) },
            label = { Text("Contact number") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.address,
            onValueChange = { viewModel.onAddressChange(it) },
            label = { Text("Home address") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.username,
            onValueChange = { viewModel.onUsernameChange(it) },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))
        Text(
            text = "Skills & Expertise",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = state.newSkill,
                onValueChange = { viewModel.onNewSkillChange(it) },
                label = { Text("Add a new skill") },
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = { viewModel.addSkill() },
                modifier = Modifier.height(56.dp)
            ) {
                Text("Add")
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            state.skills.forEach { skill ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp)
                ) {
                    Text("• $skill", modifier = Modifier.weight(1f), fontSize = 16.sp)
                    TextButton(onClick = { viewModel.removeSkill(skill) }) {
                        Text("Remove")
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { viewModel.showPreview() },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Preview Profile", fontSize = 16.sp)
        }
    }
}

@Composable
fun ProfilePreview(state: ProfileUiState, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Profile Preview",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold
        )
        
        HorizontalDivider()

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            PreviewItem(label = "Name", value = state.name)
            PreviewItem(label = "Email", value = state.email)
            PreviewItem(label = "Contact", value = state.contactNumber)
            PreviewItem(label = "Address", value = state.address)
            PreviewItem(label = "Username", value = state.username)
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Skills:", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            if (state.skills.isEmpty()) {
                Text("No skills added yet.", fontSize = 16.sp)
            } else {
                state.skills.forEach { skill ->
                    Text("• $skill", fontSize = 16.sp, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }

        Spacer(Modifier.weight(1f))
        
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Back to Edit", fontSize = 16.sp)
        }
    }
}

@Composable
fun PreviewItem(label: String, value: String) {
    Column {
        Text(text = label, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Text(text = if (value.isBlank()) "Not provided" else value, fontSize = 16.sp)
    }
}

@Composable
fun ProfileScreen(viewModel: ProfileViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    if (state.isPreview) {
        ProfilePreview(state = state, onBack = { viewModel.backToEdit() })
    } else {
        ProfileForm(state = state, viewModel = viewModel)
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun ProfileFormPreview() {
    ProfileForm(
        state = ProfileUiState(
            name = "Juan Dela Cruz",
            skills = listOf("Kotlin", "Jetpack Compose", "MVVM")
        ),
        viewModel = ProfileViewModel()
    )
}
