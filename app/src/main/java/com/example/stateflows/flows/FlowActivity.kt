package com.example.stateflows.flows

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class FlowActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val fc = flow<Int> {
            for (i in 1 until 40) {
                emit(i)
                delay(500)
            }
        }
        setContent {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                val flowVM by viewModels<FlowViewModel>()

//                FlowScreen(Modifier.fillMaxSize().padding(innerPadding), fc)
//                FlowScreen2(Modifier.fillMaxSize().padding(innerPadding),
//                    flowVM.timer.collectAsStateWithLifecycle()) {
//                    flowVM.startTimer()
//                }
                FlowScreen3(Modifier.fillMaxSize().padding(innerPadding), flowVM.timer) {
                    flowVM.startTimer()
                }
            }
        }
    }
}



@Composable
fun FlowScreen3(modifier: Modifier = Modifier, fc: StateFlow<Int>, startTimer : () -> Unit) {
    //StateFlow and SharedFlow is the key word for Hot Flow ^
    var f1 by remember { mutableIntStateOf(0) }
    var f2 by remember { mutableIntStateOf(0) }

    val scope = rememberCoroutineScope()

    Column(modifier.fillMaxSize()) {
        Text("Flow 1    -> $f1")
        Button(onClick = {
            scope.launch {
                fc.collect {
                    f1 = it
                }
            }
        }) {
            Text("Collect for t1")
        }

        Spacer(Modifier.padding(top = 50.dp))
        Text("Flow 2    -> $f2")
        Button(onClick = {
            scope.launch {
                fc.collect {
                    f2 = it
                }
            }
        }) {
            Text("Collect for t2")
        }

        Spacer(Modifier.padding(top = 50.dp))
        Text("Start Timer")
        Button(onClick = {
            startTimer()
        }) {
            Text("Start Timer")
        }

    }
}


@Composable
fun FlowScreen2(modifier: Modifier = Modifier, counterState : State<Int>, startTimer : () -> Unit) {
    // how we collect state flows with lifecycle
    // stateHoisting
    var f1 by remember { mutableIntStateOf(0) }
    var f2 by remember { mutableIntStateOf(0) }


    Column(modifier.fillMaxSize()) {
        Text("Flow 1    -> ${counterState.value}")
        Button(onClick = {
            startTimer()
        }) {
            Text("Collect for t1")
        }

        Spacer(Modifier.padding(top = 50.dp))
        Text("Flow 2    -> $f2")
        Button(onClick = {

        }) {
            Text("Collect for t2")
        }

    }
}

@Composable
fun FlowScreen(modifier: Modifier = Modifier, fc: Flow<Int>) {
    // cold state
    var f1 by remember { mutableIntStateOf(0) }
    var f2 by remember { mutableIntStateOf(0) }

    val scope = rememberCoroutineScope()

    Column(modifier.fillMaxSize()) {
        Text("Flow 1    -> $f1")
        Button(onClick = {
             scope.launch {
                 fc.collect {
                     f1 = it
                 }
             }
        }) {
            Text("Collect for t1")
        }

        Spacer(Modifier.padding(top = 50.dp))
        Text("Flow 2    -> $f2")
        Button(onClick = {
            scope.launch {
                fc.collect {
                    f2 = it
                }
            }
        }) {
            Text("Collect for t2")
        }

    }
}