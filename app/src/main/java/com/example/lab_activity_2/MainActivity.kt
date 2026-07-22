package com.example.lab_activity_2

import android.os.Bundle
import android.content.res.Configuration

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            ProfileTheme {

                ProfileScreen()

            }

        }
    }
}

private val LightColors = lightColorScheme(
    primary = Color(0xFF771C1B),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE9C9C8),
    secondary = Color(0xFF9E4744),
    surface = Color(0xFFFFFBFF),
    onSurfaceVariant = Color(0xFF5A4D4C)

)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFE0A3A0),
    onPrimary = Color(0xFF511313),
    primaryContainer = Color(0xFF651817),
    secondary = Color(0xFFD49B99),
    surface = Color(0xFF1A1110),
    onSurfaceVariant = Color(0xFFC9B8B7)

)

@Composable
fun ProfileTheme(

    darkTheme: Boolean =
        androidx.compose.foundation.isSystemInDarkTheme(),

    content: @Composable () -> Unit

) {


    MaterialTheme(
        colorScheme =
            if (darkTheme)
                DarkColors
            else
                LightColors,
        typography = Typography(),
        shapes = Shapes(
            medium = RoundedCornerShape(16.dp)

        ),
        content = content

    )

}
@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun ProfileScreen() {


    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text(

                        "My Profile",

                        style =
                            MaterialTheme.typography.titleLarge,

                        fontWeight =
                            FontWeight.Bold

                    )

                },


                navigationIcon = {
                    IconButton(
                        onClick = {}
                    ) {


                        Icon(

                            Icons.Default.Menu,
                            contentDescription = null

                        )

                    }

                },


                actions = {


                    IconButton(
                        onClick = {}
                    ) {


                        Icon(

                            Icons.Default.MoreVert,
                            contentDescription = null

                        )

                    }

                },


                colors =
                    TopAppBarDefaults.topAppBarColors(

                        containerColor =
                            MaterialTheme.colorScheme.primaryContainer

                    )

            )

        },
        floatingActionButton = {


            FloatingActionButton(

                onClick = {}

            ) {


                Icon(
                    Icons.Default.Add,
                    contentDescription = null

                )

            }

        }


    )


    { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(20.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally


        ) {
            Box(

                modifier =
                    Modifier.size(100.dp)

            ) {


                Image(

                    painter =
                        painterResource(
                            id = R.drawable.profile_photo
                        ),


                    contentDescription =
                        "Profile Picture",


                    modifier =
                        Modifier

                            .size(80.dp)
                            .clip(CircleShape)
                            .border(
                                2.dp,
                                MaterialTheme.colorScheme.primary,
                                CircleShape

                            )

                )



                Badge(

                    modifier =
                        Modifier

                            .align(
                                Alignment.BottomEnd
                            )

                )

            }

            Spacer(
                Modifier.height(16.dp)
            )
            Text(

                "Garry James Pagara",

                style =
                    MaterialTheme.typography.headlineSmall

            )



            Text(

                "Android Developer",

                style =
                    MaterialTheme.typography.bodyMedium,

                color =
                    MaterialTheme.colorScheme.onSurfaceVariant

            )
            Spacer(
                Modifier.height(20.dp)
            )
            Row(


                modifier =
                    Modifier.fillMaxWidth(),


                horizontalArrangement =
                    Arrangement.spacedBy(8.dp)


            ) {



                Button(

                    modifier =
                        Modifier.weight(1f),


                    onClick = {}

                ) {

                    Text("Message")

                }
                OutlinedButton(

                    modifier =
                        Modifier.weight(1f),


                    onClick = {}

                ) {
                    Text("Follow")

                }

            }
            Spacer(
                Modifier.height(20.dp)
            )

            Card(

                modifier =
                    Modifier.fillMaxWidth()

            ) {



                Row(
                    modifier =
                        Modifier

                            .fillMaxWidth()
                            .padding(16.dp),


                    horizontalArrangement =
                        Arrangement.SpaceEvenly


                ) {



                    StatItem(
                        "128",
                        "Posts"
                    )


                    StatItem(
                        "4.2K",
                        "Followers"
                    )


                    StatItem(
                        "96",
                        "Following"
                    )


                }

            }
            Spacer(
                Modifier.height(20.dp)
            )
            Card(

                modifier =
                    Modifier.fillMaxWidth()

            ) {



                Column(
                    modifier =
                        Modifier.padding(16.dp)

                ) {



                    InfoRow(
                        Icons.Default.Email,
                        "ada@compute.org"

                    )
                    Spacer(
                        Modifier.height(12.dp)
                    )

                    InfoRow(
                        Icons.Default.LocationOn,
                        "London, United Kingdom"
                    )


                }

            }


        }


    }

}
@Composable

fun StatItem(

    number: String,
    label: String

) {


    Column(

        horizontalAlignment =
            Alignment.CenterHorizontally

    ) {


        Text(
            number,
            style =
                MaterialTheme.typography.titleLarge

        )
        Text(
            label,
            color =
                MaterialTheme.colorScheme.onSurfaceVariant

        )


    }

}
@Composable

fun InfoRow(

    icon:
    androidx.compose.ui.graphics.vector.ImageVector,
    text: String

) {
    Row(
        verticalAlignment =
            Alignment.CenterVertically

    ) {
        Icon(
            icon,
            contentDescription = null

        )
        Spacer(
            Modifier.width(8.dp)

        )
        Text(text)


    }

}
@Preview(
    showBackground = true
)

@Composable

fun LightPreview() {


    ProfileTheme {
        ProfileScreen()

    }

}
@Preview(

    showBackground = true,
    uiMode =
        Configuration.UI_MODE_NIGHT_YES

)

@Composable

fun DarkPreview() {
    ProfileTheme(

        darkTheme = true

    ) {
        ProfileScreen()

    }

}