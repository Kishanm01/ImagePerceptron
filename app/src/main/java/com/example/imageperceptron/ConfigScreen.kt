package com.example.imageperceptron

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigScreen(
    navController: NavController,
    imageListViewModel: ImageListViewModel = viewModel(),
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Configure Images",
                        fontWeight = FontWeight.Bold,
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    titleContentColor = MaterialTheme.colorScheme.onSecondary,
                ),
                scrollBehavior = scrollBehavior
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    navController.navigate(Screen.ResultScreen.route + "/" + { imageListViewModel.imageList })
                },
                modifier = Modifier,
                shape = CircleShape,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                elevation = FloatingActionButtonDefaults.elevation(),
            ) {
                Text(text = "Start Training")
            }
        },
        floatingActionButtonPosition = FabPosition.Center,
    ) { innerPadding ->
        ConfigContent(innerPadding, imageListViewModel)
    }
}

@Composable
fun ConfigContent(
    innerPadding: PaddingValues,
    imageListViewModel: ImageListViewModel,
    //imageListViewModel: ImageListViewModel = viewModel(),
) {

    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
    ) {

        itemsIndexed(items = imageListViewModel.imageList) { index, item ->
            ImageCard(/*imageListViewModel, index,*/ item) { isSelected ->
                imageListViewModel.setImageItemIsSelectedAtIndex(index, isSelected)
            }
        }
    }
}

@Composable
fun ImageCard(
    //imageListViewModel: ImageListViewModel,
    //index: Int,
    imageItem: ImageItem,
    onStateChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .padding(8.dp)
            .clickable(
                role = Role.Checkbox,
                onClick = { onStateChange(!imageItem.isSelected) }
            ),
        shape = RoundedCornerShape(15.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            //contentAlignment = Center
        ) {
            Image(
                modifier = Modifier.size(175.dp),
                painter = painterResource(imageItem.imageId),
                contentDescription = imageItem.contentDescription,
                contentScale = ContentScale.Crop
            )
            //Text(text = "image:isSelected: ${imageItem.isSelected}")
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black,
                                Color.Transparent,
                                Color.Transparent
                            ),
                            endY = 150f
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(5.dp),
                contentAlignment = Alignment.TopEnd
            ) {
                Checkbox(
                    checked = imageItem.isSelected,
                    onCheckedChange = null/*{ isSelected ->
                        imageListViewModel.setImageItemIsSelectedAtIndex(index, isSelected)

                    }*/,
                    colors = CheckboxDefaults.colors(MaterialTheme.colorScheme.primary)
                )
            }
        }
    }
}

@Preview
@Composable
fun ConfigScreenPreview() {
    ConfigScreen(navController = rememberNavController())
}