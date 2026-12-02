package run.otium.launcher

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class AppScreenTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun `screen shows the sum`() {
        // arrange
        val state = AppState(a = 2, b = 3, sum = 5)
        // act
        compose.setContent { AppScreen(state = state) }
        // assert
        compose.onNodeWithText("2 + 3 = 5").assertIsDisplayed()
    }
}
