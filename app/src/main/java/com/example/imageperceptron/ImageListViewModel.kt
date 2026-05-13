package com.example.imageperceptron

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ImageListViewModel : ViewModel() {

    private val _imageList = mutableStateListOf(
        ImageItem(
            id = 0,
            imageId = R.drawable.b_0000,
            contentDescription = "IImage - White White White White",
            inputValList = listOf(1, 1, 1, 1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 1,
            imageId = R.drawable.b_0001,
            contentDescription = "IImage - White White White Black",
            inputValList = listOf(1, 1, 1, -1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 2,
            imageId = R.drawable.b_0010,
            contentDescription = "IImage - White White Black White",
            inputValList = listOf(1, 1, -1, 1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 3,
            imageId = R.drawable.b_0011,
            contentDescription = "IImage - White White Black Black",
            inputValList = listOf(1, 1, -1, -1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 4,
            imageId = R.drawable.b_0100,
            contentDescription = "Image - White Black White White",
            inputValList = listOf(1, -1, 1, 1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 5,
            imageId = R.drawable.b_0101,
            contentDescription = "Image - White Black White Black",
            inputValList = listOf(1, -1, 1, -1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 6,
            imageId = R.drawable.b_0110,
            contentDescription = "Image - White Black Black White",
            inputValList = listOf(1, -1, -1, 1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 7,
            imageId = R.drawable.b_0111,
            contentDescription = "Image - White Black Black Black",
            inputValList = listOf(1, -1, -1, -1),
            output = 0,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 8,
            imageId = R.drawable.b_1000,
            contentDescription = "Image - Black White White White",
            inputValList = listOf(-1, 1, 1, 1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 9,
            imageId = R.drawable.b_1001,
            contentDescription = "Image - Black White White Black",
            inputValList = listOf(-1, 1, 1, -1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 10,
            imageId = R.drawable.b_1010,
            contentDescription = "Image - Black White Black White",
            inputValList = listOf(-1, 1, -1, 1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 11,
            imageId = R.drawable.b_1011,
            contentDescription = "Image - Black White Black Black",
            inputValList = listOf(-1, 1, -1, -1),
            output = 0,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 12,
            imageId = R.drawable.b_1100,
            contentDescription = "Image - Black Black White White",
            inputValList = listOf(-1, -1, 1, 1),
            output = 1,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 13,
            imageId = R.drawable.b_1101,
            contentDescription = "Image - Black Black White Black",
            inputValList = listOf(-1, -1, 1, -1),
            output = 0,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 14,
            imageId = R.drawable.b_1110,
            contentDescription = "Image - Black Black Black White",
            inputValList = listOf(-1, -1, -1, 1),
            output = 0,
            isPassed = null,
            isSelected = false
        ),
        ImageItem(
            id = 15,
            imageId = R.drawable.b_1111,
            contentDescription = "Image - Black Black Black Black",
            inputValList = listOf(-1, -1, -1, -1),
            output = 0,
            isPassed = null,
            isSelected = false
        )
    )

    val imageList: List<ImageItem> = _imageList

    fun setImageItemIsSelectedAtIndex(index: Int, isSelected: Boolean) {
        _imageList[index] = _imageList[index].copy(isSelected = isSelected)
    }

    fun setImageItemIsPassedAtIndex(index: Int, output: Float) {
        if (output > 0.5) _imageList[index] = _imageList[index].copy(isPassed = true)
        else
            _imageList[index] = imageList[index].copy(isPassed = false)
    }
}