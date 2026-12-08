
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClerkJUnitTest {

    Clerk clerk;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {

    }

    @AfterAll
    static void tearDownAfterClass() throws Exception {

    }

    @BeforeEach
    void setUp() throws Exception {
        clerk = new Clerk("John", 25, 3, "Manager");
    }

    @AfterEach
    void tearDown() throws Exception {

    }

    @Test
    void testGetJob() {
        assertEquals("Manager", clerk.getJob());
    }

    @Test
    void testToString() {
        assertEquals("Clerk [job=Manager]", clerk.toString());
    }

}
