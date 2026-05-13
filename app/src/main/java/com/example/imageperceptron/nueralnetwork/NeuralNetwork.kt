//package com.example.imageperceptron.nueralnetwork
//
//class NeuralNetwork(val numOfHiddenNeurons: Int) {
//    val layers = arrayOfNulls<Layer>(Layer.LayerType.values().size)
//
//    init {
//        layers[0] = Layer(this, Layer.LayerType.I)
//        layers[1] = Layer(this, Layer.LayerType.H)
//        layers[2] = Layer(this, Layer.LayerType.O)
//    }
//
//    fun forwardProp(input: DoubleArray): NeuralNetwork {
//        for (i in layers.indices) {
//            when (layers[i]!!.layerType) {
//                Layer.LayerType.I -> {
//                    var j = 0
//                    while (j < layers[i]!!.neurons!!.size) {
//                        layers[i]!!.neurons!![j]!!.output = input[j]
//                        j++
//                    }
//                }
//
//                Layer.LayerType.H -> {
//                    var j = 0
//                    while (j < layers[i]!!.neurons!!.size) {
//                        var weightSum = 0.0
//                        var k = 0
//                        while (k < layers[i]!!.neurons!![0]!!.weights!!.size) {
//                            weightSum += layers[i]!!.neurons!![j]!!.weights!![j] * layers[i - 1]!!.neurons!![k]!!.output
//                            k++
//                        }
//                        layers[i]!!.neurons!![j]!!.applyActivationFunction(weightSum)
//                        j++
//                    }
//                }
//
//                Layer.LayerType.O -> {
//                    var weightSum = 0.0
//                    var j = 0
//                    while (j < layers[i]!!.neurons!![0]!!.weights!!.size) {
//                        weightSum += layers[i]!!.neurons!![0]!!.weights!![j] * layers[i - 1]!!.neurons!![j]!!.output
//                        j++
//                    }
//                    layers[i]!!.neurons!![0]!!.applyActivationFunction(weightSum)
//                }
//            }
//        }
//        return this
//    }
//
//    fun backPropError(targetResult: Double): NeuralNetwork {
//        val iNeuron = layers[0]!!.neurons
//        val hNeuron = layers[1]!!.neurons
//        val oNeuron = layers[layers.size - 1]!!.neurons!![0]!!
//        oNeuron.error = (targetResult - oNeuron.output) * oNeuron.derivative()
//        for (i in oNeuron.weights!!.indices) oNeuron.weights!![i] =
//            oNeuron.weights!![i] + LEARNING_RATE * oNeuron.error * hNeuron!![i]!!.output
//        for (i in hNeuron!!.indices) {
//            hNeuron[i]!!.error = oNeuron.weights!![i] * oNeuron.error * hNeuron[i]!!
//                .derivative()
//            for (j in hNeuron[0]!!.weights!!.indices) hNeuron[i]!!.weights!![j] =
//                hNeuron[i]!!.weights!![j] + LEARNING_RATE * hNeuron[i]!!.error * iNeuron!![j]!!.output
//        }
//        return this
//    }
//
//    companion object {
//        const val NUM_OF_INPUT_NEURONS = 2
//        const val NUM_OF_OUTPUT_NUERONS = 1
//        private const val LEARNING_RATE = 0.1
//    }
//}