package run.otium.launcher

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/**
 * Stateless screen: renders [state], owns nothing.
 *
 * @param state what to show
 */
@Composable
fun AppScreen(state: AppState) {
    Text(text = "${state.a} + ${state.b} = ${state.sum}")
}
