package com.example.imageperceptron

import androidx.annotation.DrawableRes

data class ImageItem(
    val id: Int,
    @DrawableRes val imageId: Int,
    val contentDescription: String,
    val inputValList: List<Int>,
    val output: Int,
    var isPassed: Boolean?,
    val isSelected: Boolean,
)



