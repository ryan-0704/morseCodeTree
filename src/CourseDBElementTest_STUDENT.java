import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CourseDBElementTest_STUDENT {

    private CourseDBElement element1;
    private CourseDBElement element2;

    @BeforeEach
    public void setUp() {
        element1 = new CourseDBElement("CMSC204", 12345, 4, "SC450", "Prof. Smith");
        element2 = new CourseDBElement("CMSC203", 54321, 3, "SC460", "Dr. Doe");
    }

    @Test
    public void testParameterizedConstructorAndGetters() {
        assertEquals("CMSC204", element1.getID());
        assertEquals(12345, element1.getCRN());
        assertEquals(4, element1.getCredits());
        assertEquals("SC450", element1.getRoomNum());
        assertEquals("Prof. Smith", element1.getInstructor());
    }

    @Test
    public void testSetters() {
        element1.setID("CMSC207");
        element1.setCRN(22222);
        element1.setCredits(5);
        element1.setRoomNum("SC400");
        element1.setInstructor("Dr. Strange");

        assertEquals("CMSC207", element1.getID());
        assertEquals(22222, element1.getCRN());
        assertEquals(5, element1.getCredits());
        assertEquals("SC400", element1.getRoomNum());
        assertEquals("Dr. Strange", element1.getInstructor());
    }

    @Test
    public void testCompareTo() {
        CourseDBElement element3 = new CourseDBElement("CMSC208", 12345, 3, "SC500", "Dr. Who");
        assertEquals(0, element1.compareTo(element3));
        assertTrue(element2.compareTo(element1) > 0);
        assertTrue(element1.compareTo(element2) < 0);
    }

    @Test
    public void testEqualsAndHashCode() {
        CourseDBElement copy = new CourseDBElement("CMSC204", 12345, 4, "SC450", "Prof. Smith");
        assertEquals(element1, copy);
        assertEquals(element1.hashCode(), copy.hashCode());

        assertNotEquals(element1, element2);
    }

    @Test
    public void testToString() {
        String expected = "Course ID=CMSC204, CRN=12345, Credits=4, Room number=SC450, Instructor=Prof. Smith";
        assertEquals(expected, element1.toString());
    }
}
