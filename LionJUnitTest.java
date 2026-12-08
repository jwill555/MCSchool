
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LionJUnitTest {

    private Lion lion;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
    }

    @AfterAll
    static void tearDownAfterClass() throws Exception {
    }

    @BeforeEach
    void setUp() throws Exception {
        lion = new Lion("Simba", 5, "African Lion", "Golden");
    }

    @AfterEach
    void tearDown() throws Exception {
    }

    @Test
    void testGetName() {
        assertEquals("Simba", lion.getName());
    }

    @Test
    void testGetAge() {
        assertEquals(5, lion.getAge());
    }

    @Test
    void testEquals() {
        Lion another = new Lion("Simba", 5, "African Lion", "Golden");

        assertEquals(lion, another);
    }

    @Test
    void testNotEquals() {
        Lion another = new Lion("Simba", 6, "African Lion", "Golden");

        assertNotEquals(lion, another);
    }

    @Test
    void testHashCode() {
        Lion another = new Lion("Simba", 5, "African Lion", "Golden");

        assertEquals(lion.hashCode(), another.hashCode());
    }

    @Test
    void testToString() {
        String output = lion.toString();

        assertTrue(output.contains("Simba"));
        assertTrue(output.contains("5"));
        assertTrue(output.contains("African Lion"));
        assertTrue(output.contains("Golden"));
    }

}
