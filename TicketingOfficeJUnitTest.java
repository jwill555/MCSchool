
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    // setUp()
    void setUp() {
        office = new TicketingOffice("Red", 20.0, 15.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Red", office.getColor());
        assertEquals(20.0, office.getLength());
        assertEquals(15.0, office.getWidth());
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
	void testSetSize()
	{
    	office.setSize(30,50);
    	assertEquals(30.0, office.getLength());
    	assertEquals(50, office.getWidth());
	}
	
	@Test
	void testSetColor()
	{
    	office.setColor("Blue");
    	assertEquals(office.getColor(),"Blue");
	}

    @Test
	void testSetBuildingType()
	{
    	office.setBuildingType("Office");
    	assertEquals(office.getBuildingType(),"Office");
	}
     
    @Test
    void testToString() {
        String expected = "TicketingOffice [color=Red, length=20.0, width=15.0, buildingType=Ticketing Office]";

        assertEquals(expected, office.toString());
    }
	
}
