package run.otium.launcher

import org.assertj.core.api.Assertions.assertThat
import org.junit.Test

class AppViewModelTest {
    @Test
    fun `state holds the sum of its inputs`() {
        // arrange
        val expected = AppState(a = 2, b = 3, sum = 5)
        // act
        val actual = AppViewModel(a = 2, b = 3).state.value
        // assert
        assertThat(actual).isEqualTo(expected)
    }
}
