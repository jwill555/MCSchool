
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {

    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {

        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");

        circus.addAnimal(dog);

        List<Animal> animals = circus.getAnimals();

        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddHorse() {

        Horse horse = new Horse("Spirit", 4, "Mustang", "Brown");

        circus.addAnimal(horse);

        assertEquals(1, circus.getAnimals().size());
        assertEquals("Spirit", circus.getAnimals().get(0).getName());
    }

    @Test
    void testDisplayAnimals() {

        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");

        circus.addAnimal(dog);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));

            circus.displayAnimal(0);
        }
        finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("Shila"));
    }

    @Test
    void testSortAnimalsByAge() {

        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        Horse horse = new Horse("Spirit", 4, "Mustang", "Brown");
        Lion lion = new Lion("Simba", 2, "African Lion", "Golden");

        circus.addAnimal(dog);
        circus.addAnimal(horse);
        circus.addAnimal(lion);

        List<Animal> sorted = circus.sortAnimalByAge();

        assertEquals("Simba", sorted.get(0).getName());
        assertEquals("Shila", sorted.get(1).getName());
        assertEquals("Spirit", sorted.get(2).getName());
    }

    @Test
    void testSortAnimalsByName() {

        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        Horse horse = new Horse("Spirit", 4, "Mustang", "Brown");
        Lion lion = new Lion("Simba", 2, "African Lion", "Golden");

        circus.addAnimal(dog);
        circus.addAnimal(horse);
        circus.addAnimal(lion);

        List<Animal> sorted = circus.sortAnimalByName();

        assertEquals("Shila", sorted.get(0).getName());
        assertEquals("Simba", sorted.get(1).getName());
        assertEquals("Spirit", sorted.get(2).getName());
    }

    @Test
    void testSearchAnimalByName() {

        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");

        circus.addAnimal(dog);

        Animal result = circus.searchAnimalByName("Shila");

        assertNotNull(result);
        assertEquals("Shila", result.getName());
    }

    @Test
    void testSearchAnimalNotFound() {

        Animal result = circus.searchAnimalByName("Unknown");

        assertNull(result);
    }

}
