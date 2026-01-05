import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;

public class CourseDBStructureTest_STUDENT {

	private CourseDBStructure cds;

	@Before
	public void setUp() throws Exception {
		cds = new CourseDBStructure("Testing", 10);
	}

	@Test
	public void testAddAndGet() throws IOException {
		CourseDBElement course = new CourseDBElement("CMSC204", 12345, 4, "SC450", "Professor A");
		cds.add(course);
		CourseDBElement result = cds.get(12345);
		assertNotNull(result);
		assertEquals(12345, result.getCRN());
	}

	@Test
	public void testAddDuplicate() throws IOException {
		CourseDBElement course1 = new CourseDBElement("CMSC204", 12345, 4, "SC450", "Professor A");
		CourseDBElement course2 = new CourseDBElement("CMSC204", 12345, 4, "SC451", "Professor B");
		cds.add(course1);
		cds.add(course2);
		CourseDBElement result = cds.get(12345);
		assertEquals("SC451", result.getRoomNum());
	}

	@Test
	public void testShowAll() {
		cds.add(new CourseDBElement("CMSC204", 11111, 4, "SC100", "Prof X"));
		cds.add(new CourseDBElement("CMSC203", 22222, 3, "SC101", "Prof Y"));
		cds.add(new CourseDBElement("CMSC202", 33333, 4, "SC102", "Prof Z"));

		ArrayList<String> all = cds.showAll();
		assertEquals(3, all.size());
		assertTrue(all.get(0).contains("CMSC"));
	}

	@Test
	public void testGetTableSize() {
		assertEquals(10, cds.getTableSize());
		
	}

	@Test
	public void testGet4KPrime() {
		int prime = CourseDBStructure.get4KPrime(500);
		assertTrue(isPrime(prime));
		assertEquals(3, prime % 4);
	}

	@Test
	public void testGetNonexistentCRN() {
		try {
			cds.get(99999);
			fail("Expected IOException to be thrown for nonexistent CRN");
		} catch (IOException e) {

		}
	}

	private static boolean isPrime(int num) {
		if (num <= 1)
			return false;
		if (num == 2 || num == 3)
			return true;
		if (num % 2 == 0)
			return false;

		for (int i = 3; i * i <= num; i += 2) {
			if (num % i == 0)
				return false;
		}
		return true;
	}
}
