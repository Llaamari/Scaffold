package com.example.scaffold.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.scaffold.R
import androidx.navigation.NavController
import com.example.scaffold.ui.components.ScreenTopBar

@Composable
fun InfoScreen(navController: NavController) {
    Scaffold(
        topBar = {
            ScreenTopBar(
                stringResource(R.string.info_title),
                navController
            )
        }
    ) { innerPadding ->
        Text(
            text = stringResource(R.string.info_screen),
            modifier = Modifier.padding(innerPadding)
        )
    }
}
