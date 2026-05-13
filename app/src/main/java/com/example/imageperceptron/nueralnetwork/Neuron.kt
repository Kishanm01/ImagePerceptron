//package com.example.imageperceptron.nueralnetwork
//
//import java.util.stream.IntStream
//
//class Neuron(layerType: Layer.LayerType, numOfWeights: Int) {
//    @JvmField
//    var output = 0.0
//
//    @JvmField
//    var error = 0.0
//
//    @JvmField
//    var weights: DoubleArray? = null
//    private val layerType: Layer.LayerType? = null
//
//    init {
//        this.layerType = layerType
//        if (layerType != Layer.LayerType.I) {
//            weights = DoubleArray(numOfWeights)
//            IntStream.range(0, numOfWeights)
//                .forEach { x: Int -> weights.get(x) = 0.5 - Math.random() }
//        }
//    }
//
//    fun applyActivationFunction(weightedSum: Double) {
//        output = 1.0 / (1 + Math.exp(-1.0 * weightedSum))
//    }
//
//    fun derivative(): Double {
//        return output * (1.0 - output)
//    }
//}