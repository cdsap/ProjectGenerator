package spike

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ConsumerTest {
    @Test
    fun consumesNestedProducer() {
        assertEquals("from nested producer", consume())
    }
}
