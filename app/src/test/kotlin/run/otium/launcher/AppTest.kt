package run.otium.launcher

import org.assertj.core.api.Assertions.assertThat
import org.junit.Test

class AppTest {
    @Test
    fun `add returns the sum of two ints`() {
        // arrange
        val expected = 5
        // act
        val actual = add(2, 3)
        // assert
        assertThat(actual).isEqualTo(expected)
    }
}
