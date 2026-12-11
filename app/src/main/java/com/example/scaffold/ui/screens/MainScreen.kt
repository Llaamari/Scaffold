package com.example.scaffold.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.scaffold.R
import androidx.navigation.NavController
import com.example.scaffold.ui.components.MainTopAppBar

@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = {
            MainTopAppBar(
                stringResource(R.string.home_title),
                navController
            )
        }
    ) { innerPadding ->
        Text(
            text = stringResource(R.string.home_screen),
            modifier = Modifier.padding(innerPadding)
        )
    }
}
