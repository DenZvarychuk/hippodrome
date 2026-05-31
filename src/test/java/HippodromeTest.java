import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class HippodromeTest {

    private final List<Horse> horses = createHorses(30);

    private List<Horse> createHorses(int count) {
        List<Horse> horses = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            horses.add(new Horse("name" + i, (double) i / 10));
        }
        return horses;
    }

    private final Hippodrome hippodrome = new Hippodrome(horses);

    @Test
    void throwIfHorsesIsNull() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Hippodrome(null));
        assertEquals("Horses cannot be null.", e.getMessage());
    }

    @Test
    void throwIfHorsesIsEmpty() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Hippodrome(List.of()));
        assertEquals("Horses cannot be empty.", e.getMessage());
    }

    @Test
    void getHorsesUnmodifiable() {
        List<Horse> actualHorses = hippodrome.getHorses();
        assertAll(
                () -> assertEquals(horses.size(), actualHorses.size()),
                () -> assertIterableEquals(horses, actualHorses)
        );
    }

    @Test
    void getHorsesReturnsImmutable() {
        assertAll(
                () -> assertThrows(UnsupportedOperationException.class, () -> hippodrome.getHorses().add(new Horse("name", 2.4))),
                () -> assertThrows(UnsupportedOperationException.class, () -> hippodrome.getHorses().remove(0))
        );
    }

    @Test
    void verifyMove() {
        List<Horse> mockHorses = new ArrayList<>();

        for (int i = 1; i <= 50; i++) {
            mockHorses.add(mock(Horse.class));
        }

        Hippodrome hippodrome = new Hippodrome(mockHorses);
        hippodrome.move();

        for (Horse horse : mockHorses) {
            verify(horse).move();
        }

    }

    @Test
    void shouldReturnWinner() {
        List<Horse> horses = List.of(
                new Horse("first", 10),
                new Horse("second", 1)
        );

        Hippodrome hippodrome = new Hippodrome(horses);
        hippodrome.move();

        Horse winner = hippodrome.getWinner();

        assertEquals("first", winner.getName());

    }

}
