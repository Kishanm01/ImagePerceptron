package com.example.imageperceptron

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    Scaffold(

        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                title = {
                    Text(
                        text = "HOME",
                        fontWeight = FontWeight.Bold,
                    )
                })
        },

        ) { innerPadding ->
        MainContent(navController, innerPadding)
    }
}

@Composable
fun MainContent(navController: NavController, innerPadding: PaddingValues) {
    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 8.dp, end = 8.dp, top = 16.dp)
    ) {
        ElevatedCard(
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp,
            ),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            modifier = Modifier
                .padding(bottom = 16.dp)
                .fillMaxWidth()
        ) {
            Row {
                var bool = remember { mutableStateOf(false)}
//                Checkbox(
//
//                    checked = bool.value,
//                    onCheckedChange = { //isSelected ->
//                        !bool
//                        //imageItem.isSelected = it
//                        //imageItem.isSelected = isSelected
//                        //Log.i("ConfigScreen", "checked: ${imageItem.id}: ${imageItem.isSelected}")
//                    },
//                    colors = CheckboxDefaults.colors(MaterialTheme.colorScheme.primary)
//                )
                Text(
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(8.dp),
                    textAlign = TextAlign.Center,
                    text = "Welcome to AI Image Training"
                )
            }
        }
        Divider(
            modifier = Modifier.padding(bottom = 8.dp),
            thickness = 5.dp,
            color = MaterialTheme.colorScheme.inverseSurface,
        )

        ElevatedCard(
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp,
            ),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier
                .padding(top = 16.dp, bottom = 16.dp)
                .fillMaxWidth()
        ) {
            Image(
                modifier = Modifier
                    .padding(top = 8.dp, bottom = 8.dp)
                    .size(200.dp)
                    .align(Alignment.CenterHorizontally),
                painter = painterResource(id = R.drawable.b_1001),
                contentDescription = "Image Block",
                contentScale = ContentScale.Fit,
            )
            Text(
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .padding(16.dp),
                //textAlign = TextAlign.Center,
                text =
                """
        The perceptron recognizes 4 blocks image to make a decision if an image is BRIGHT or DARK.
        If it contains 2,3, or 4 white pixels, it is BRIGHT
        If it contains 0 or 1 white pixels, it is DARK
        Start training perceptron by choosing at least 4 image blocks.
        """.trimIndent(),
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { navController.navigate(Screen.ConfigScreen.route) }) {
                Text(text = "Next")
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun MainScreenPreview() {
    MainScreen(rememberNavController())
}