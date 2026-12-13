package com.basar.footballlive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.basar.footballlive.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FootballLiveTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PublicHomeScreen()
                }
            }
        }
    }
}

@Composable
fun PublicHomeScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(20.dp))
        Text("⚽ FOOTBALL LIVE MATCH CENTER", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(Modifier.height(6.dp))
        Text("● LIVE", color = BrightGreen, fontWeight = FontWeight.Bold, fontSize = 13.sp)

        Spacer(Modifier.height(20.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = DarkCard),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("ফ্রেন্ডলি ম্যাচ", color = TextMuted, fontSize = 13.sp)
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Team A", color = TextWhite, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Text("0 - 0", color = TextWhite, fontWeight = FontWeight.ExtraBold, fontSize = 32.sp)
                    Text("Team B", color = TextWhite, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                }
                Spacer(Modifier.height(12.dp))
                Text("45:00", color = AccentPurple, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Spacer(Modifier.height(4.dp))
                Text("UPCOMING", color = TextMuted, fontSize = 12.sp)
            }
        }
    }
}
