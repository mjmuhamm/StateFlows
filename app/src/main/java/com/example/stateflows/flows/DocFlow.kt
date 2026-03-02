package com.example.stateflows.flows

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

class DocFlow {
    val intFlow = flow<Int> {
        for (i in 1 until 10) {
            emit(i)
            delay(500)
        }
    }
}

fun main() {
    val d = DocFlow()
    runBlocking {
        d.intFlow.collect {
            println("Main sync $it")
        }
    }
}