import jdk.jfr.Description;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HorseTest {

    @Test
    public void throwIfNameIsNull() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse(null, 2.4)) ;
        assertEquals("Name cannot be null.", e.getMessage());
    }

    @Test
    public void throwIfNameIsEmpty() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse("", 2.4));
        assertEquals("Name cannot be blank.", e.getMessage());
    }

    @Test
    public void throwIfSpeedIsNegative(){
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse("name", -1));
        assertEquals("Speed cannot be negative.", e.getMessage());
    }

    @Test
    public void throwIfDistanceIsNegative() {

    }
}