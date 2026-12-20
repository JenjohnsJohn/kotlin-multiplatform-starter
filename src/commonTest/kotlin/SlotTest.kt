package schedule
import kotlin.test.*
class SlotTest {
    @Test fun boundaries() {
        val first=Slot(10,20)
        assertFalse(first.overlaps(Slot(20,21)))
        assertTrue(first.overlaps(Slot(9,11)))
        assertFailsWith<IllegalArgumentException>{ Slot(20,20) }
    }
}
