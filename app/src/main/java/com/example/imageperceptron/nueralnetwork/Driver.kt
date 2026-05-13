//package com.example.imageperceptron.nueralnetwork
//
//import java.util.stream.IntStream
//
//object Driver {
//    var TRAINING_DATA =
//    arrayOf(
//        arrayOf(doubleArrayOf(1.0, 0.0, 0.0), doubleArrayOf(0.0)),
//        arrayOf(doubleArrayOf(1.0, 0.0, 1.0), doubleArrayOf(1.0)),        ),
//        arrayOf(doubleArrayOf(1.0, 1.0, 0.0), doubleArrayOf(1.0)),
//        arrayOf(doubleArrayOf(1.0, 1.0, 1.0), doubleArrayOf(0.0))
//    )
//
//    @JvmStatic
//    fun main(args: Array<String>) {
//        val neuralNetwork = NeuralNetwork(1)
//        // result
//        val result = DoubleArray(TRAINING_DATA.size)
//        IntStream.range(0, 100).forEach { j: Int ->
//            IntStream.range(0, TRAINING_DATA.size).forEach { i: Int ->
//                println(
//                    neuralNetwork.forwardProp(
//                        TRAINING_DATA[i][0]
//                    ).backPropError(TRAINING_DATA[i][j][0])
//                )
//            }
//        }
//        //train
//    }
//}