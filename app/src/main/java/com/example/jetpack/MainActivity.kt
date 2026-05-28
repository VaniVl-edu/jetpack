package com.example.jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FieldText()
        }
    }
}

// 1) Первый текст «Good job!»
@Preview(showBackground = true)
@Composable
fun FirstText() {
    Text("Good job!")
}

// 2) Текст «Good job!» с модификаторами
@Preview(showBackground = true)
@Composable
fun SecondText() {
    Text(
        modifier = Modifier
            .background(Color.Yellow)
            .width(200.dp)
            .height(100.dp)
            .wrapContentHeight(),
        text = "Good job!",
        fontSize = 40.sp,
        fontStyle = FontStyle.Italic,
        color = Color.Red,
        fontFamily = FontFamily.Cursive,
        textAlign = TextAlign.Center
    )
}

// 3) Три текста
@Preview(showBackground = true)
@Composable
fun ThreeText() {
    Text("Good job!")
    Text("Хорошая работа!")
    Text("Error!")
}

// 4) Расположение текста в Column
@Preview(showBackground = true)
@Composable
fun ColumnTexts() {
    Column {
        Text("Good job!")
        Text("Хорошая работа!")
        Text("Error!")
    }
}

// 5) Расположение текста и картинки в Row
@Preview(showBackground = true)
@Composable
fun RowTexts() {
    Row {
        Image(
            painter = painterResource(R.drawable.ic_launcher_background),
            contentDescription = "Image in Row",
            modifier = Modifier.size(45.dp)
        )
        Text("Good job!")
    }
}

// 6) Расположение текста и иконки в Box
@Preview(showBackground = true)
@Composable
fun BoxTexts() {
    Box {
        Icon(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Image in Row",
            modifier = Modifier.size(30.dp)
        )
        Text("Good job!")
    }
}

// 7) Поле ввода
@Preview(showBackground = true)
@Composable
fun FieldText() {
    var message = remember { mutableStateOf("") }
    Column {
        TextField(
            value = message.value,
            onValueChange = { newText -> message.value = newText }
        )
        Text(message.value)
    }
}

// 8) Кнопка
@Preview(showBackground = true)
@Composable
fun ButtonText() {
    val numberForButton = remember { mutableStateOf(0) }
    Button(
        modifier = Modifier
            .size(
                width = 350.dp,
                height = 150.dp
            ),
        onClick = { numberForButton.value += 1 },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFFF80AB)
        ),
        shape = MaterialTheme.shapes.extraLarge,
        border = BorderStroke(
            width = 2.dp,
            color = Color(0xFF7B1FA2)
        ),
        enabled = true
    ) {
        Text(
            text = "Push Me!",
            fontSize = 30.sp,
            color = Color.Black
        )
    }
}

// 9) Ленивые строки и колонки
@Preview(showBackground = true)
@Composable
fun LazyLists() {
    Column(
        modifier = Modifier
            .size(width = 400.dp, height = 750.dp)
            .background(Color.LightGray)
    ) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        ) {
            items(count = 15) { itemId ->
                Image(
                    painter = painterResource(
                        id = R.drawable.ic_launcher_background
                    ),
                    contentDescription = "Image in LazyRow - $itemId",
                    modifier = Modifier
                        .padding(
                            top = 10.dp,
                            bottom = 10.dp,
                            start = 7.5.dp,
                            end = 7.5.dp
                        )
                        .clip(CircleShape)
                )
            }
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(count = 100) { itemId ->
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 7.5.dp, start = 10.dp),
                    text = "Text in LazyColumn: $itemId",
                    color = Color.DarkGray,
                    fontSize = 25.sp,
                    fontFamily = FontFamily.Serif,
                    textAlign = TextAlign.Left
                )
            }
        }
    }
}