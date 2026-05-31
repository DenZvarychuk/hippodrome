import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.MockedStatic;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;

class HorseTest {

    Horse horse = new Horse("name", 2.4);

    public static Stream<String> provideInvalidNames() {
        return Stream.of(
                "",
                " ",
                "   "
        );
    }

    @Test
    void throwIfNameIsNull() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse(null, 2.4));
        assertEquals("Name cannot be null.", e.getMessage());
    }

    @ParameterizedTest
    @MethodSource("provideInvalidNames")
    void throwIfNameIsEmpty(String invalidName) {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Horse(invalidName, 2.4));
        assertEquals("Name cannot be blank.", e.getMessage());
    }

    @Test
    void throwIfSpeedIsNegative() {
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
    void getName(){
        assertEquals("name", horse.getName());
    }

    @Test
    void getSpeed(){
        assertEquals(2.4, horse.getSpeed());
    }

    @Test
    void getDistance(){
        assertEquals(0, horse.getDistance());
    }


    @Test
    void increaseDistanceInMove() {
        double initialDistance = horse.getDistance();

        try (MockedStatic<Horse> mockedHorse = mockStatic(Horse.class)) {
            mockedHorse.when(() -> Horse.getRandomDouble(0.2, 0.9))
                    .thenReturn(0.5);

            horse.move();

            assertEquals(initialDistance + 1.2, horse.getDistance());

            mockedHorse.verify(() -> Horse.getRandomDouble(0.2, 0.9));

        }

    }

}
