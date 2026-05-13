package com.example.imageperceptron.neuralnetwork1

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.imageperceptron.ImageListViewModel

class NeuralNetwork {
    var hiddenWeights: DoubleArray = doubleArrayOf(0.0, 0.0, 0.0, 0.0, 0.0)
    
    //var hiddenWeights: Array<Double> = Array(5) { (Math.random() * 2) - 1 }
    private val output = 0.0

    //private val inputValues = Array(imageList.size) { Array(5) { 1 } }

//    init {
//        imageList.forEachIndexed { i, imageItem ->
//            for (j in 1..4) {
//                inputValues[i][j] = imageItem.inputValList[j - 1]
//            }
//        }
//    }

    fun imageTraining(hiddenWeights: Array<Double>): NeuralNetwork {


        return this
    }

    fun imageTesting(outputValue: Array<Int>): NeuralNetwork {

        //var neuralNetwork = NeuralNetwork()
        return this
    }

//    fun main(): String {
//        //return hiddenWeights.joinToString(",")
//        //return hiddenWeights.contentToString()
//        //return hiddenWeights.contentDeepToString()
//    }
}

@Composable
fun maintest(imageListViewModel: ImageListViewModel = viewModel()) {
    val selectedImageList =
        imageListViewModel.imageList.filter { imageItem -> !imageItem.isSelected }
    //val test = NeuralNetwork(selectedImageList)
    //Text(text = test.main())
}

@Preview(showBackground = true)
@Composable
fun prevMainTest() {
    maintest()
}