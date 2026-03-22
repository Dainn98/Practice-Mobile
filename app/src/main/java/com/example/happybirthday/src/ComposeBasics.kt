package com.example.happybirthday.src

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.material3.Text
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.R
import com.example.happybirthday.ui.theme.ComposeBasicsTheme

class ComposeBasics : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeBasicsTheme {
                Column {
//                    ShownImage()
                    ShownImage(R.drawable.bg_compose_background)
                    ShownText()
                }
            }
        }
    }
}

@Composable
fun ShownText(modifier: Modifier = Modifier){
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
    ) {
        Text(text = stringResource(
            id = R.string.heading_practice),
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        Text(text = stringResource(
            id= R.string.intro_practice),
            modifier=Modifier.padding(start=16.dp,end=16.dp),
            textAlign = TextAlign.Justify
            )
        Text(text = stringResource(
            id= R.string.body_practice),
            modifier=Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
    }
}

@Composable
fun ShownImage( imagePath: Int, modifier: Modifier = Modifier){
    Image(
        painter = painterResource(imagePath),
        contentDescription = null,
    )
}

@Preview(showBackground = true)
@Composable
fun ComposeBasicsPreview() {
    ComposeBasicsTheme {
        Column() {
            ShownImage(R.drawable.bg_compose_background)
            ShownText()
        }
    }
}