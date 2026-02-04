package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.border

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            NewsScreen()
        }
    }
}

@Composable
fun NewsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // 1. Top Content Area (Image + Overlay)
        Box(modifier = Modifier.weight(1f)) {
            Image(
                painter = painterResource(id = R.drawable.city),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Cinematic Gradient Overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.5f),
                                Color.Black
                            )
                        )
                    )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, end = 20.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val barHeight = 4.dp
                val barWidth = 45.dp

                // Active bar (Yellow)
                Box(modifier = Modifier.width(barWidth).height(barHeight).background(Color(0xFFFFC107), RoundedCornerShape(2.dp)))
                Spacer(Modifier.width(6.dp))
                // Inactive bars
                Box(modifier = Modifier.width(barWidth).height(barHeight).background(Color.White.copy(alpha = 0.3f), RoundedCornerShape(2.dp)))
                Spacer(Modifier.width(6.dp))
                Box(modifier = Modifier.width(barWidth).height(barHeight).background(Color.White.copy(alpha = 0.3f), RoundedCornerShape(2.dp)))
                Spacer(Modifier.width(6.dp))
                Box(modifier = Modifier.width(barWidth).height(barHeight).background(Color.White.copy(alpha = 0.3f), RoundedCornerShape(2.dp)))
            }
            // Article Details
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(24.dp)
            ) {
                Text(
                    text = "TECH",
                    color = Color.Black,
                    fontSize = 11.sp, // Slightly smaller to match the photo's scale
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        // 1. Add the border first
                        .border(
                            width = 1.dp,
                            color = Color.White.copy(alpha = 0.2f), // Very subtle light border
                            shape = RoundedCornerShape(50) // Creates the perfect pill shape
                        )
                        // 2. Add the transparent yellow background
                        .background(
                            color = Color(0xFFFFC107).copy(alpha = 0.5f), // 50% transparency
                            shape = RoundedCornerShape(50)
                        )
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "The Future of \nUrban Living",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 38.sp
                )

                Spacer(Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Person, null, tint = Color.Gray, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Sarah Chen", color = Color.Gray, fontSize = 14.sp)
                    Spacer(Modifier.width(20.dp))
                    Icon(Icons.Filled.AccessTime, null, tint = Color.Gray, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("8 min read", color = Color.Gray, fontSize = 14.sp)
                }
            }
        }

        // 2. Bottom Navigation Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(Color.Black),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem(Icons.Filled.Newspaper, "NEWS", true)
            BottomNavItem(Icons.Filled.Campaign, "PROMOS", false)
            BottomNavItem(Icons.Filled.Settings, "SETTINGS", false)
        }
    }
}

@Composable
fun BottomNavItem(icon: ImageVector, label: String, isSelected: Boolean) {
    val color = if (isSelected) Color.White else Color.Gray
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = label, tint = color, modifier = Modifier.size(24.dp))
        Text(text = label, color = color, fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }
}