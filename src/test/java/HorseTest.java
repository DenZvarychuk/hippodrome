import jdk.jfr.Description;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HorseTest {

    Horse horse = new Horse("name", 2.4);

    @Test
    void throwIfNameIsNull() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse(null, 2.4)) ;
        assertEquals("Name cannot be null.", e.getMessage());
    }

    @Test
    void throwIfNameIsEmpty() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse("", 2.4));
        assertEquals("Name cannot be blank.", e.getMessage());
    }

    @Test
    void throwIfSpeedIsNegative(){
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse("name", -1));
        assertEquals("Speed cannot be negative.", e.getMessage());
    }

    @Test
    void throwIfDistanceIsNegative() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse("name", 2, -1));
        assertEquals("Distance cannot be negative.", e.getMessage());
    }

    @Test
    void testConstructor() {
        assertAll("Constructor test",
                () -> assertNotNull(horse),
                () -> assertEquals("name", horse.getName()),
                () -> assertEquals(2.4, horse.getSpeed()),
                () -> assertEquals(0, horse.getDistance())
        );
    }

    @Test
    void increaseDistanceInMove() {
        double initialDistance = horse.getDistance();

        try (MockedStatic<Horse> mockedHorse = mockStatic(Horse.class)) {
            mockedHorse.when( () -> Horse.getRandomDouble(0.2, 0.9))
                    .thenReturn(0.5);

            horse.move();

            assertEquals(initialDistance + 1.2, horse.getDistance());
        }

    }

}