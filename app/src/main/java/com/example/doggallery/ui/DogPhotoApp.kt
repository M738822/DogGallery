package com.example.doggallery.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doggallery.R
import com.example.doggallery.ui.screens.HomeScreen
import com.example.doggallery.viewmodel.DogViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogApp() {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()  // Comportamiento de scroll para la barra superior
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection), // Permite que la barra superior reaccione al scroll
        topBar = { DogTopBar(scrollBehavior = scrollBehavior) }
    ) {
        Surface(modifier = Modifier.fillMaxSize()) {
            val dogViewModel: DogViewModel = viewModel()
            HomeScreen(
                dogUiState = dogViewModel.dogUiState,  // Pasa el estado de la UI al HomeScreen
                contentPadding = it  // Ajusta el padding para que no quede debajo de la barra superior
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogTopBar(
    scrollBehavior: TopAppBarScrollBehavior,  // Controla cómo la barra reacciona al scroll
    modifier: Modifier = Modifier
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = stringResource(id = R.string.app_name),  // Muestra el nombre de la app
                style = MaterialTheme.typography.headlineMedium
            )
        },
        scrollBehavior = scrollBehavior
    )
}



