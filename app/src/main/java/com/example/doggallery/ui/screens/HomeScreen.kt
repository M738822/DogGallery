package com.example.doggallery.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.doggallery.R
import com.example.doggallery.model.DogPhoto
import com.example.doggallery.viewmodel.DogUiState

@Composable
fun HomeScreen(
    dogUiState: DogUiState,               // Estado de la UI (Loading, Success, Error)
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    Scaffold(
        topBar = { DogTopBar() },         // Barra superior de la pantalla
        content = { innerPadding ->       // Contenido principal
            when (dogUiState) {
                is DogUiState.Loading -> LoadingScreen(  // Pantalla de carga
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )

                is DogUiState.Success -> PhotosGridScreen(  // Pantalla con fotos
                    photos = dogUiState.photos,
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = contentPadding
                )

                is DogUiState.Error -> ErrorScreen(  // Pantalla de error
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogTopBar() {
    TopAppBar(
        title = {
            Text(
                text = "Dog Gallery",  // Título de la app
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color.White
                )
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(  // Colores de la barra
            containerColor = Color(0xFF6C63FF),
            titleContentColor = Color.White
        )
    )
}

@Composable
fun DogPhotoCard(photo: DogPhoto, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        AsyncImage(  // Carga de imagen desde URL usando Coil
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(photo.url)
                .crossfade(true)
                .build(),
            contentDescription = stringResource(R.string.dog_image),
            modifier = Modifier.fillMaxSize(),
            error = painterResource(id = R.drawable.error),       // Imagen si falla la carga
            placeholder = painterResource(id = R.drawable.loader_2), // Imagen de carga
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun PhotosGridScreen(
    photos: List<DogPhoto>,  // Lista de fotos a mostrar
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),  // Grid adaptativo según tamaño
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 4.dp),
        contentPadding = contentPadding
    ) {
        items(
            items = photos,
            key = { photo -> photo.id }  // Clave única para cada item
        ) { photo ->
            DogPhotoCard(
                photo = photo,
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxWidth()
                    .aspectRatio(1.5f)
            )
        }
    }
}

@Composable
fun PhotosHorizontalGallery(
    photos: List<DogPhoto>,  // Galería horizontal alternativa
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = photos,
            key = { it.id }
        ) { photo ->
            DogPhotoCard(
                photo = photo,
                modifier = Modifier
                    .width(200.dp)
                    .aspectRatio(1.5f)
            )
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.loading),
            contentDescription = "Loading"
        )
    }
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.error_load_2), // Imagen de error
            contentDescription = "Error Loading"
        )
        Text(text = stringResource(R.string.problem_with_connection)) // Mensaje de error
    }
}

// Pantalla de resultado simple (texto)
@Composable
fun ResultScreen(photos: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(text = photos)
    }
}



