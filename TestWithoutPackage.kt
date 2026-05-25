import org.junit.Assert.assertEquals
import org.junit.Test

class TestWithoutPackage {
    @Test
    fun test() {
        assertEquals("world", MainWithoutPackage.hello())
    }
}
