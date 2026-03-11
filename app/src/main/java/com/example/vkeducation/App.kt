package com.example.vkeducation

import androidx.compose.ui.graphics.vector.ImageVector

data class App(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    val icon: ImageVector
)