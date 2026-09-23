package com.example.semi_final_exam.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.semi_final_exam.domain.model.User
import java.util.Calendar

@Composable
fun ProfileScreen(user: User, onLogout: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // TODO 12a: a green Card that says "You successfully logged in!"
        //          and under it "Welcome back, <fullName>."
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "You successfully logged in!",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B5E20)
                )
                Text(
                    text = "Welcome back, ${user.fullName}.",
                    color = Color(0xFF1B5E20)
                )
            }
        }

        // TODO 12b: Text "My Profile" as a heading
        Text(
            text = "My Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        HorizontalDivider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))

        // TODO 12c: four ProfileRow(...) calls: Full name, Email, Birthdate, User ID
        ProfileRow("Full name", user.fullName)
        ProfileRow("Email", user.email)
        ProfileRow("Birthdate", user.birthdate)

        // BONUS TODO 14d (Part G only): an "Age" row goes here
        val ageVal = ageFrom(user.birthdate)
        if (ageVal != null) {
            ProfileRow("Age", ageVal.toString())
        } else {
            ProfileRow("Age", "(unknown)")
        }

        ProfileRow("User ID", user.id)

        Spacer(modifier = Modifier.height(16.dp))

        // TODO 12d: Button "Log out" -> onLogout()
        Button(
            onClick = onLogout,
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Log out",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// GIVEN (read it, do not change it): one label with its value under it
@Composable
fun ProfileRow(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

// TODO 14 Show the user's age on the Profile screen
fun ageFrom(birthdate: String): Int? {
    // TODO 14a: split "2004-05-17" at "-" into year, month, day as Int?
    val parts = birthdate.split("-")
    if (parts.size != 3) return null

    val year = parts[0].toIntOrNull() ?: return null
    val month = parts[1].toIntOrNull() ?: return null
    val day = parts[2].toIntOrNull() ?: return null

    // TODO 14b: read today's year, month and day from Calendar.getInstance()
    val today = Calendar.getInstance()
    val todayYear = today.get(Calendar.YEAR)
    val todayMonth = today.get(Calendar.MONTH) + 1 // Calendar months are 0-based
    val todayDay = today.get(Calendar.DAY_OF_MONTH)

    // TODO 14c: age = this year - birth year, minus 1 if birthday hasn't happened yet
    var age = todayYear - year
    if (todayMonth < month || (todayMonth == month && todayDay < day)) {
        age--
    }
    return age
}
