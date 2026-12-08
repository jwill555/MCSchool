
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DogJUnitTest {

    Dog dog;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
    }

    @AfterAll
    static void tearDownAfterClass() throws Exception {
    }

    @BeforeEach
    void setUp() throws Exception {
        dog = new Dog("Max", 5, "Golden Retriever", "Gold");
    }

    @AfterEach
    void tearDown() throws Exception {
    }

    @Test
    void testGetName() {
        assertEquals("Max", dog.getName());
    }

    @Test
    void testGetAge() {
        assertEquals(5, dog.getAge());
    }

    @Test
    void testClone() {
        Dog clonedDog = dog.clone();

        assertNotSame(dog, clonedDog);
        assertEquals(dog, clonedDog);
    }

    @Test
    void testEquals() {
        Dog anotherDog = new Dog("Max", 5, "Golden Retriever", "Gold");

        assertEquals(dog, anotherDog);
    }

    @Test
    void testToString() {
        assertEquals("", dog.toString());
    }

}
