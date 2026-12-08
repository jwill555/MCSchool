import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
	void testSetSize()
	{
    	arena.setSize(30,50);
    	assertEquals(arena.getLength(),30);
    	assertEquals(arena.getWidth(),50);
	}

    @Test
	void testSetColor()
	{
    	arena.setColor("Red");
    	assertEquals(arena.getColor(),"Red");
	}

    @Test
	void testSetBuildingType()
	{
    	arena.setBuildingType("Mansion");
    	assertEquals(arena.getBuildingType(),"Mansion");
	}
      
    @Test
	void testToString()
	{
    	assertEquals(arena.toString(),"Arena [color=" + "Blue" + ", length=" + "100.0" + ", width=" + "50.0" + ", buildingType=" + "Arena" + "]");
	}
    
    
}
