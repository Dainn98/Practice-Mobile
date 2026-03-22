package com.example.happybirthday.src

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Spacer
//import androidx.compose.material3.Text
//import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.R
import com.example.happybirthday.ui.theme.BcardTheme

class BCard: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            BcardTheme{
                Surface(modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD2E8D4)) {
                    BCardApp()
                }
            }
        }
    }
}

@Composable
private fun BCardApp() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceAround,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
//        1.
        Column(
            modifier = Modifier.padding(top= 150.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .background(Color(0xFF073042))
            )
            Text(
                text = "Pham Tuan Anh",
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp,
                color = Color(0xFF073042),
                modifier = Modifier.padding(top = 8.dp)
            )

            Text(
                text = "Android Developer",
                fontSize = 14.sp,
            )
        }
        Column(
            modifier = Modifier.padding(bottom = 50.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BCardInfo(
                description = "+84 987069605",
                textColor = Color(0xFF3ddc84),
                icon = R.drawable.settings_phone_24dp_1f1f1f
            )
            BCardInfo(
                description = "@AndroidDev",
                textColor = Color(0xFF3ddc84),
                icon = R.drawable.link_24dp_1f1f1f
            )
            BCardInfo(
                description="23020010@vnu.edu.vn",
                textColor = Color(0xFF3ddc84),
                icon = R.drawable.email_24dp_1f1f1f
            )

        }
    }
}

@Composable
private fun BCardInfo(
    modifier: Modifier = Modifier,
    description: String,
    textColor: Color,
    icon: Int = 0,
){
    if (icon != 0) {
        Row(
            modifier = modifier
                .padding(4.dp)
                .width(250.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(icon),
                tint = Color(0xFF006D3B),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.size(20.dp))
            Text(
                text = description,
                color = Color(0xFF073042),
                fontSize = 16.sp
//                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BCardPreview() {
    BcardTheme {
        Surface(modifier = Modifier.fillMaxSize(),
            color = Color(0xFFD2E8D4)) {
            BCardApp()
        }
    }
}

