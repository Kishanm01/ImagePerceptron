package com.example.imageperceptron.neuralnetwork1

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.imageperceptron.ImageListViewModel

class NetworkViewModel(
    imageListViewModel: ImageListViewModel
    // selectedImageList: List<ImageItem>
) : ViewModel() {
    private val _neuralNetwork = NeuralNetwork()

    //val neuralNetwork = _neuralNetwork
    val imageList = imageListViewModel.imageList
    //var _hiddenWeights: Array<Double> = Array(5) { (Math.random() * 2) - 1 }

    //    private val getHiddenWeights: Array<Double>
//        get() {
//            return hiddenWeights
//        }

    private val selectedImageList =
        imageListViewModel.imageList.filter { imageItem -> !imageItem.isSelected }

    //var inputList = getInputValueList()
    var inputList = getInputValueList()
    fun getInputValueList(): Array<IntArray> {
        var input = Array<IntArray>(selectedImageList.size) { IntArray(4) }
        input.forEachIndexed { i, ints ->
            for (j in 1..4) {
                ints[j - 1] = selectedImageList[i].inputValList[j - 1]
            }

        }
        return input
    }

    fun imageTraining(hiddenWeights: List<Double>): NeuralNetwork {


        return _neuralNetwork
    }


    fun imageTesting(outputValue: Array<Int>): NeuralNetwork {

        return _neuralNetwork
    }

    fun updateImageResult() {

    }

}

@Composable
fun main2(imageListViewModel: ImageListViewModel = viewModel()) {

    val test = NetworkViewModel(imageListViewModel)
    //test.neuralNetwork = test.imageTraining(test.hiddenWeights)
    Text(test.inputList.contentDeepToString())
}

@Preview(showBackground = true)
@Composable
fun main2prev() {
    main2()
}

