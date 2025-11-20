package com.example.simpletimer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.simpletimer.views.MainScreen

class MainActivity : ComponentActivity() {

    // * Android way of initialising ViewModel
    // * It will create android specific viewmodel instance which will outlive the lifecycle of activity
//    private val viewModel by viewModels<MainScreenViewModel>()
    // * But sometimes we will be deep down in compose screens, so we would be having the direct access
    // * to the activity for initializing our viewmodel
    // * So, we can use compose version to initialize our viewmodel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            MainScreen()
        }
    }



}