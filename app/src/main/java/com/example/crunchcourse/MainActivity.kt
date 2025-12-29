package com.example.crunchcourse


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * The MainActivity is the entry point.
 * In Compose, we use 'setContent' instead of 'setContentView(R.layout...)'.
 */




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // MaterialTheme provides the styling (Colors, Typography, Shapes)
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ComposeCrashCourseApp()
                }
            }
        }
    }
}

/**
 * * TOPIC 1: Composable Functions
 * * Every UI element is a function marked with @Composable.
 * */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComposeCrashCourseApp() {
    // TOPIC 2: State Management
    var counter by remember { mutableStateOf(0) }
    var showList by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Compose Crash Course") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { counter++ }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { paddingValues ->
        // TOPIC 3: Layouts (Column, Row, Box)
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            SectionHeader(title = "1. Basic Text & State")
            Text(
                text = "Counter Value: $counter",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            SectionHeader(title = "2. Interaction & Rows")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { if (counter > 0) counter-- }) {
                    Text("Decrease")
                }
                OutlinedButton(onClick = { counter = 0 }) {
                    Text("Reset")
                }
            }


            SectionHeader(title = "3. Conditional UI & Animation")
            Button(
                onClick = { showList = !showList },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (showList) Color.Red else Color.DarkGray
                )
            ) {
                Text(if (showList) "Hide List" else "Show List")
            }

            AnimatedVisibility(visible = showList) {
                MyListSection()
            }

            if (!showList) {
                CardExample()
            }
        }
    }
}

@Composable
fun MyListSection() {
    val itemsList = listOf("Modifiers", "State", "Side Effects", "Theming", "Navigation")

    Column(modifier = Modifier.height(200.dp)) {
        Text("Learning Path:", style = MaterialTheme.typography.labelLarge)
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                .padding(8.dp)
        ) {
            items(itemsList) { item ->
                ListItem(
                    headlineContent = { Text(item) },
                    leadingContent = { Icon(Icons.Default.Favorite, contentDescription = null) }
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun CardExample() {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Pro Tip", fontWeight = FontWeight.Bold)
            Text(
                "Use Modifiers to handle clicks, padding, and constraints!",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.fillMaxWidth(),
        color = Color.Gray
    )
}

/**
 * * TOPIC 6: THE PREVIEW
 * * Adding @Preview allows Android Studio to render the UI without running the app.
 * * You must click the 'Split' or 'Design' tab in the top right of Android Studio.
 * */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    MaterialTheme {
        ComposeCrashCourseApp()
    }
}
