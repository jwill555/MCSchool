
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HorseJUnitTest {

    private Horse horse;

    @BeforeEach
    void setUp() {
        horse = new Horse("Spirit", 4, "Mustang", "Brown");
    }

    @Test
    void testGetName() {
        assertEquals("Spirit", horse.getName());
    }

    @Test
    void testGetAge() {
        assertEquals(4, horse.getAge());
    }

    @Test
    void testNotEqualsWithDifferentAge() {
        Horse different = new Horse("Spirit", 5, "Mustang", "Brown");

        assertNotEquals(horse, different);
    }

    @Test
    void testEquals() {
        Horse another = new Horse("Spirit", 4, "Mustang", "Brown");

        assertEquals(horse, another);
    }

    @Test
    void testHashCode() {
        Horse another = new Horse("Spirit", 4, "Mustang", "Brown");

        assertEquals(horse.hashCode(), another.hashCode());
    }

    @Test
    void testToStringContainsAllFields() {
        String output = horse.toString();

        assertTrue(output.contains("Spirit"));
        assertTrue(output.contains("4"));
        assertTrue(output.contains("Mustang"));
        assertTrue(output.contains("Brown"));
    }

}
