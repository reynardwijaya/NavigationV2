package com.example.navigationv3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Screen1(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Halaman 1")
        Button(onClick = { navController.navigate(Screen2Route) }) {
            Text(text = "Ke Halaman 2")
        }
        Button(onClick = { navController.navigate(Screen3Route) }) {
            Text(text = "Ke Halaman 3")
        }
    }
}

@Composable
fun Screen2(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Halaman 2")
        Button(onClick = { navController.navigate(Screen1Route) }) {
            Text(text = "Ke Halaman 1")
        }
        Button(onClick = { navController.navigate(Screen3Route) }) {
            Text(text = "Ke Halaman 3")
        }
    }
}

@Composable
fun Screen3(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Halaman 3")
        Button(onClick = { navController.navigate(Screen1Route) }) {
            Text(text = "Ke Halaman 1")
        }
        Button(onClick = { navController.navigate(Screen2Route) }) {
            Text(text = "Ke Halaman 2")
        }
    }
}