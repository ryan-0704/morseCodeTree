import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class CourseDBManager implements CourseDBManagerInterface {

	CourseDBStructure cds;

	public CourseDBManager() {
		cds = new CourseDBStructure(100);

	}

	@Override
	public void add(String id, int crn, int credits, String roomNum, String instructor) {
		// TODO Auto-generated method stub
		cds.add(new CourseDBElement(id, crn, credits, roomNum, instructor));

	}

	@Override
	public CourseDBElement get(int crn) {
		// TODO Auto-generated method stub
		CourseDBElement res = null;
		try {
			return cds.get(crn);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("crn wasnt found");
			return null;
		}
	}

	@Override
	public void readFile(File input) throws FileNotFoundException {
		// TODO Auto-generated method stub
		if (!input.exists()) {
	        throw new FileNotFoundException("File not found");
	    }
		
		Scanner scan = new Scanner(input);

		while (scan.hasNextLine()) {
			String line = scan.nextLine();
			Scanner lineScan = new Scanner(line);

				String id = lineScan.next();
				int crn = Integer.parseInt(lineScan.next());
				int credits = Integer.parseInt(lineScan.next());
				String room = lineScan.next();
				StringBuilder instructor = new StringBuilder();
				while (lineScan.hasNext()) {
					instructor.append(lineScan.next() + " ");
				}
				String name = instructor.toString().trim();

				cds.add(new CourseDBElement(id, crn, credits, room, name));
			
		}

	}

	@Override
	public ArrayList<String> showAll() {
		// TODO Auto-generated method stub
		return cds.showAll();
	}

}
