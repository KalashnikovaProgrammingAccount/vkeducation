package com.example.vkeducation.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vkeducation.domain.model.App

@Composable
fun AppListScreen(
    apps: List<App>,
    onAppClick: (App) -> Unit,
    onLogoClick: (App) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(apps) { app ->
            AppItem(
                app = app,
                onClick = { onAppClick(app) },
                onLogoClick = { onLogoClick(app) }
            )
        }
    }
}

@Composable
fun AppItem(
    app: App,
    onClick: () -> Unit,
    onLogoClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Иконка теперь через painterResource (работает с Int-ресурсом)
        Icon(
            painter = painterResource(id = app.iconRes),
            contentDescription = null,
            modifier = Modifier
                .size(48.dp)
                .clickable { onLogoClick() }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
                .clickable { onClick() }
        ) {
            Text(
                text = app.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = app.description,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = app.category,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            )
        }
    }
}