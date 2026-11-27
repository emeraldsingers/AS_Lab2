package com.example.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Screen2() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF222222))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Bank Wallet", color = Color.White, fontSize = 18.sp)
            Icon(Icons.Default.Settings, contentDescription = "menu", tint = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFFF1010))
                .padding(16.dp)
        ) {
            Text("My Balance", color = Color.White, fontSize = 16.sp)
            Text("$8654.58", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Citi Bank", color = Color.White, fontWeight = FontWeight.Bold)
            Text("58745781025 ASRFDS", color = Color.White, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Box(modifier = Modifier.width(16.dp).height(4.dp).background(Color.Red))
            Spacer(modifier = Modifier.width(4.dp))
            Box(modifier = Modifier.size(4.dp).clip(CircleShape).background(Color.Gray))
            Spacer(modifier = Modifier.width(4.dp))
            Box(modifier = Modifier.size(4.dp).clip(CircleShape).background(Color.Gray))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Transactions", color = Color.White, fontWeight = FontWeight.Bold)
            Text("See all", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(8.dp))

        TransactionRow("CCD", "03 Jan, 2020 | 12:23", "-$4.56", "C", Color(0xFFD32F2F))
        TransactionRow("MacDonald", "26 Dec, 2019 | 07:58", "-$12.58", "M", Color(0xFFFFC107))
        TransactionRow("Transfer", "19 Dec, 2019 | 18:07", "-$80.00", "T", Color(0xFF455A64))

        Spacer(modifier = Modifier.height(8.dp))

        Text("My Cards", color = Color.White, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Add, contentDescription = "add", tint = Color.White, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(24.dp))
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White)
                    .padding(12.dp)
            ) {
                Text("****8546", fontSize = 12.sp)
                Text("$1252.25", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("08/24", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Icon(Icons.Default.Home, contentDescription = "home", tint = Color.White, modifier = Modifier.size(30.dp))
            Icon(Icons.Default.Person, contentDescription = "profile", tint = Color.Gray, modifier = Modifier.size(30.dp))
            Icon(Icons.Default.Settings, contentDescription = "settings", tint = Color.Gray, modifier = Modifier.size(30.dp))
        }
    }
}

@Composable
fun TransactionRow(name: String, date: String, price: String, letter: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text(letter, color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(name, color = Color.White, fontWeight = FontWeight.Bold)
            Text(date, color = Color.LightGray, fontSize = 12.sp)
        }
        Text(price, color = Color.White, fontWeight = FontWeight.Bold)
    }
}
