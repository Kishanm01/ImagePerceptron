//package com.example.imageperceptron.nueralnetwork
//
//import java.util.stream.IntStream
//
//class Layer(neuralNetwork: NeuralNetwork, @JvmField val layerType: LayerType) {
//    @JvmField
//    var neurons: Array<Neuron?>? = null
//
//    init {
//        when (layerType) {
//            LayerType.I -> {
//                neurons = arrayOfNulls(NeuralNetwork.NUM_OF_INPUT_NEURONS)
//                IntStream.range(0, NeuralNetwork.NUM_OF_INPUT_NEURONS).forEach { i: Int ->
//                    neurons.get(i) = Neuron(
//                        layerType, 0
//                    )
//                }
//            }
//
//            LayerType.H -> {
//                neurons = arrayOfNulls(neuralNetwork.numOfHiddenNeurons)
//                IntStream.range(0, neuralNetwork.numOfHiddenNeurons).forEach { i: Int ->
//                    neurons.get(i) = Neuron(
//                        layerType, NeuralNetwork.NUM_OF_INPUT_NEURONS
//                    )
//                }
//            }
//
//            LayerType.O -> {
//                neurons = arrayOfNulls(NeuralNetwork.NUM_OF_OUTPUT_NUERONS)
//                neurons.get(0) = Neuron(layerType, neuralNetwork.numOfHiddenNeurons)
//            }
//        }
//    }
//
//    enum class LayerType {
//        I, H, O
//    }
//}