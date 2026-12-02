package run.otium.launcher

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

private const val TAG = "MainActivity"

/** Entry point: wires [AppViewModel] state into [AppScreen]. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG, "started, logLevel=${BuildConfig.LOG_LEVEL}")
        setContent {
            val viewModel = viewModel { AppViewModel(a = 2, b = 3) }
            val state by viewModel.state.collectAsState()
            AppScreen(state = state)
        }
    }
}
