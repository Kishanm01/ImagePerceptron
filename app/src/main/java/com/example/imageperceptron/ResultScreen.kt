package com.example.imageperceptron

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun ResultScreen(navController: NavController) {
    LoadData()
}

@Composable
fun LoadData() {
    var loading by remember { mutableStateOf(false) }
//    LaunchedEffect(key1 = true) {
//
//    }

    if (loading) return
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            modifier = Modifier.width(64.dp),
            color = MaterialTheme.colorScheme.secondary,
        )
    }
}

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun ResultScreen(navController: NavController) {
//    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
//    Scaffold(
//        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
//        topBar = {
//            CenterAlignedTopAppBar(
//                title = {
//                    Text(
//                        text = "Train Result",
//                        fontWeight = FontWeight.Bold,
//                    )
//                },
//                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.secondary,
//                    titleContentColor = MaterialTheme.colorScheme.onSecondary,
//                ),
//                scrollBehavior = scrollBehavior
//            )
//        },
//        floatingActionButton = {
//            ExtendedFloatingActionButton(
//                onClick = {
//                    //navController.navigate(route = Screen.ResultScreen.route)
//                },
//                modifier = Modifier,
//                shape = CircleShape,
//                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
//                containerColor = MaterialTheme.colorScheme.secondaryContainer,
//                elevation = FloatingActionButtonDefaults.elevation(),
//            ) {
//                Text(text = "Start Training")
//            }
//        },
//        floatingActionButtonPosition = FabPosition.Center,
//    ) { innerPadding ->
//        //ResultContent(innerPadding)
//
//
//    }
//}

//@Composable
//fun ResultContent(
//    innerPadding: PaddingValues,
//    imageListViewModel: ImageListViewModel = viewModel()
//) {
//    val selectedImageList =
//        imageListViewModel.imageList.filter { imageItem -> !imageItem.isSelected }
//    val inputListArray = arrayListOf<List<Int>>()
//    selectedImageList.forEach { item -> inputListArray.add(item.inputValList) }
//    //NeuralNetwork()
//    //val selectedImageInputValueList = selectedImageList
//    //val test1 = NeuralNetwork(selectedImageList = selectedImageList)
//    //val test = NeuralNetwork(imageListViewModel.imageList)
//    val testImageList = imageListViewModel.imageList.filter { imageItem -> !imageItem.isSelected }
////    Text(
////        text = inputListArray.toString()/*imageListViewModel.imageList[15].contentDescription*/,
////        modifier = Modifier.padding(innerPadding)
////    )
//
//}

@Preview(showBackground = true)
@Composable
fun ResultScreenPreview() {
    ResultScreen(navController = rememberNavController())

}