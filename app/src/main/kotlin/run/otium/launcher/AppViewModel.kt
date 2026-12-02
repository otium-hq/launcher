package run.otium.launcher

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Owns [AppState] for [AppScreen].
 *
 * @param a first input
 * @param b second input
 */
class AppViewModel(
    a: Int,
    b: Int,
) : ViewModel() {
    private val mutableState = MutableStateFlow(AppState(a = a, b = b, sum = add(a, b)))
    val state: StateFlow<AppState> = mutableState.asStateFlow()
}
