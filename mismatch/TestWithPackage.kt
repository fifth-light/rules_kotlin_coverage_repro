package example

import org.junit.Assert.assertEquals
import org.junit.Test

class TestWithPackage {
    @Test
    fun test() {
        assertEquals("world", MainWithPackage.hello())
    }
}
