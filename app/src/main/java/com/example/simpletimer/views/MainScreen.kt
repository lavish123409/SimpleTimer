package com.example.simpletimer.views

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simpletimer.viewmodel.MainScreenViewModel
import com.example.simpletimer.TimerEvent
import com.example.simpletimer.services.SoundService

import com.example.simpletimer.ui.theme.WhiteColor
import com.example.simpletimer.ui.theme.BlueColor
import com.example.simpletimer.ui.theme.Dimensions
import com.example.simpletimer.ui.theme.RedColor

@Composable
fun MainScreen() {

    val mainScreenViewModel : MainScreenViewModel = viewModel<MainScreenViewModel>()
    val context = LocalContext.current

    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier.
        fillMaxWidth()
            .fillMaxHeight()
            .background(WhiteColor)
    ) {
        OutlinedTextField(
            // * We are taking the duration value as state instead of string because we want to
            // * use this value while setting the timer
            value = mainScreenViewModel.duration,
            onValueChange = { text : String ->
                mainScreenViewModel.changeDuration(text)
            },
            placeholder = { Text("5") },
            label = { Text("Duration (in minutes)")},
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            enabled = !mainScreenViewModel.isTimerRunning,
            isError = mainScreenViewModel.durationError.isNotEmpty(),
            supportingText = {
                if(mainScreenViewModel.durationError.isNotEmpty()) Text(mainScreenViewModel.durationError)
            },
            modifier = Modifier.
            padding(Dimensions.screenPadding),
        )
        Button(
            onClick = { mainScreenViewModel.startTimer() },
            enabled = !mainScreenViewModel.isTimerRunning,
            shape = RoundedCornerShape(Dimensions.buttonCornerRadius),
            colors = ButtonDefaults.buttonColors(containerColor = BlueColor),
            modifier = Modifier.
            fillMaxWidth()
                .padding(Dimensions.buttonHorizontalPadding, 0.dp)
        ) {
            Text("Start")
        }
        Button(
            onClick = { mainScreenViewModel.stopTimer() },
            enabled = mainScreenViewModel.isTimerRunning,
            shape=RoundedCornerShape(Dimensions.buttonCornerRadius),
            colors = ButtonDefaults.buttonColors(containerColor = RedColor),
            modifier = Modifier.
            fillMaxWidth()
                .padding(Dimensions.buttonHorizontalPadding, 0.dp)
        ) {
            Text("Stop")
        }
    }


    LaunchedEffect(Unit) {
        mainScreenViewModel.timerEvent.collect { event ->
            when (event) {

                is TimerEvent.StartTimer -> {
                    val intent = Intent(context, SoundService::class.java)
                    intent.putExtra("interval", event.intervalMillis)
                    context.startForegroundService(intent)
                }

                TimerEvent.StopTimer -> {
                    val intent = Intent(context, SoundService::class.java)
                    context.stopService(intent)
                }
            }
        }
    }


}