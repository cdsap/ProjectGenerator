package consumer

import org.junit.Assert.assertEquals
import org.junit.Test

class ConsumerTest {
    @Test
    fun usesProducer() {
        assertEquals(42, answer())
    }
}
