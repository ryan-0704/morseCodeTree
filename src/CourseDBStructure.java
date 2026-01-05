import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;

public class CourseDBStructure implements CourseDBStructureInterface {
	private LinkedList<CourseDBElement>[] table;
	
	public CourseDBStructure(String test, int size) {		
	    table = new LinkedList[size];
	    for (int i = 0; i < size; i++) {
	        table[i] = new LinkedList<>();
	    }
	}


	public CourseDBStructure(int num) {
		double load = 1.5;
		double num2 = num / load;
		int size = get4KPrime((int) num2);
		table = new LinkedList[size];

		for (int i = 0; i < size; i++) {
			table[i] = new LinkedList<>();
		}

	}

	@Override
	public void add(CourseDBElement element) {
		// TODO Auto-generated method stub

		int index = element.hashCode() % table.length;
		if (index < 0) {
			index += table.length;
		}
		for (int i = 0; i < table[index].size(); i++) {
			CourseDBElement exist = table[index].get(i);
			if (exist.getCRN() == element.getCRN()) {
				table[index].set(i, element);
				break;
			}

		}

		table[index].add(element);
	}

	@Override
	public CourseDBElement get(int crn) throws IOException {
		// TODO Auto-generated method stub
		for (int i = 0; i < table.length; i++) {
			for (int j = 0; j < table[i].size(); j++) {
				if (table[i].get(j).getCRN() == crn) {
					return table[i].get(j);
				}

			}

		}
	    throw new IOException("CRN " + crn + " not found.");

	}

	@Override
	public ArrayList<String> showAll() {
		// TODO Auto-generated method stub
		ArrayList<String> str = new ArrayList<>();
		for (int i = 0; i < table.length; i++) {
			for (CourseDBElement val : table[i]) {
				str.add(val.toString() + "\n");
			}

		}
		return str;
	}

	@Override
	public int getTableSize() {
		// TODO Auto-generated method stub
		return table.length;
	}

	public static int get4KPrime(int num) {
		int prime = num;
		while (!isPrime(prime) || !(prime % 4 == 3)) {
			prime++;
		}
		return prime;

	}

	private static boolean isPrime(int num) {
		if (num <= 1) {
			return false;
		}

		if (num == 3) {
			return true;
		}
		if (num == 2) {
			return true;
		}
		if (num % 2 == 0) {
			return false;
		}

		for (int i = 3; i < num; i += 2) {
			if (num % i == 0) {
				return false;

			}
		}
		return true;

	}

}
