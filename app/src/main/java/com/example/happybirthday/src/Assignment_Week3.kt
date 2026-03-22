package com.example.happybirthday.src

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.Assignment_Week3Theme

data class TodoItem(val id: Int, val label: String, val context: String)

class Assignment_Week3 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Assignment_Week3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Assignment_Week3App()
                }
            }
        }
    }
}

@Composable
fun Assignment_Week3App() {
    // Fake data list
    val todoList = remember {
        mutableStateListOf(
            TodoItem(1, "Learning", "Study Jetpack Compose for 2 hours"),
            TodoItem(2, "Gym", "Leg day at 1 AM"),
            TodoItem(3, "Work", "Meeting with team about project XYZ"),
            TodoItem(4, "Shopping", "Buy some milk and eggs for my protein"),
            TodoItem(5, "Health", "Drink 20 liters of water a day for a fuckin gymmer"),
            TodoItem(6, "Reading", "Reading tung tung sahor"),
            TodoItem(7, "Coding", "Complete the Android app"),
            TodoItem(8, "Cleaning", "Clean skibidi"),
            TodoItem(9, "Finance", "Pay the youtube premium bill"),
            TodoItem(10, "Relax", "SigmaDuck")
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Todo App",
            fontSize = 42.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 20.dp, top = 20.dp)
        )
        // dung cho large list
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(todoList) { item ->
                TodoCard(item)
            }
        }
    }
}

@Composable
fun TodoCard(item: TodoItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = item.label,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.context,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Assignment_Week3Preview() {
    Assignment_Week3Theme {
        Assignment_Week3App()
    }
}
