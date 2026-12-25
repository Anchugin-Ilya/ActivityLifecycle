package com.example.activitylifecycle

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.activitylifecycle.ui.theme.ActivityLifecycleTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifecycleTest", "onCreate called")
        setContent {
            ActivityLifecycleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LifecycleScreen()
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LifecycleTest", "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifecycleTest", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifecycleTest", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifecycleTest", "onStop called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LifecycleTest", "onRestart called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifecycleTest", "onDestroy called")
    }
}

@Composable
fun LifecycleScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Activity Lifecycle Demo")
    }
}

@Preview(showBackground = true)
@Composable
fun LifecyclePreview() {
    ActivityLifecycleTheme {
        LifecycleScreen()
    }
}