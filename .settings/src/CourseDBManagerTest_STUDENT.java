import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CourseDBManagerTest_STUDENT {

    private CourseDBManager manager;

    @BeforeEach
    public void setUp() {
        manager = new CourseDBManager();
    }

    @Test
    public void testAddAndGet() {
        manager.add("CMSC204", 12345, 4, "SC450", "Professor Smith");
        CourseDBElement element = manager.get(12345);

        assertNotNull(element);
        assertEquals("CMSC204", element.getID());
        assertEquals(12345, element.getCRN());
        assertEquals(4, element.getCredits());
        assertEquals("SC450", element.getRoomNum());
        assertEquals("Professor Smith", element.getInstructor());
    }

    @Test
    public void testShowAll() {
        manager.add("CMSC203", 11111, 3, "SC200", "John Doe");
        manager.add("CMSC204", 22222, 4, "SC300", "Jane Doe");

        ArrayList<String> allCourses = manager.showAll();

        assertEquals(2, allCourses.size());
        assertTrue(allCourses.get(0).contains("CMSC203") || allCourses.get(1).contains("CMSC203"));
        assertTrue(allCourses.get(0).contains("CMSC204") || allCourses.get(1).contains("CMSC204"));
    }

    @Test
    public void testReadFile() throws Exception {
        File testFile = new File("test_courses.txt");

        try (PrintWriter writer = new PrintWriter(testFile)) {
            writer.println("CMSC204 33333 4 SC450 Jane Doe");
            writer.println("CMSC205 44444 3 SC460 John Smith");
        }

        manager.readFile(testFile);

        assertNotNull(manager.get(33333));
        assertNotNull(manager.get(44444));
        assertEquals("Jane Doe", manager.get(33333).getInstructor());
        assertEquals("John Smith", manager.get(44444).getInstructor());

        if (testFile.exists()) {
            testFile.delete();
        }
    }

   
}
