import java.util.Objects;

public class CourseDBElement implements Comparable {
	private String courseID;
	private int crn;
	private int credits;
	private String roomNumber;
	private String instructor;

	public CourseDBElement() {
		courseID = null;
		crn = 0;
		credits = 0;
		roomNumber = null;
		instructor = null;
	}

	public CourseDBElement(String courseID, int crn, int credits, String roomNumber, String instructor) {
		this.courseID = courseID;
		this.crn = crn;
		this.credits = credits;
		this.roomNumber = roomNumber;
		this.instructor = instructor;
	}

	public CourseDBElement(CourseDBElement element) {
		courseID = element.courseID;
		crn = element.crn;
		credits = element.credits;
		roomNumber = element.roomNumber;
		instructor = element.instructor;
	}

	public String getID() {
		return courseID;
	}

	public void setID(String courseID) {
		this.courseID = courseID;
	}

	public int getCRN() {
		return crn;
	}

	public void setCRN(int crn) {
		this.crn = crn;
	}

	public int getCredits() {
		return credits;
	}

	public void setCredits(int credits) {
		this.credits = credits;
	}

	public String getRoomNum() {
		return roomNumber;
	}

	public void setRoomNum(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getInstructor() {
		return instructor;
	}

	public void setInstructor(String instructor) {
		this.instructor = instructor;
	}
	
	@Override
	public int compareTo(Object t) {
		CourseDBElement o = (CourseDBElement) t;
		if (this.crn == o.crn) {
			return 0;
		} else if (this.crn > o.crn) {
			return 1;
		} else {
			return -1;
		}
		// TODO Auto-generated method stub
	}

	@Override
	public int hashCode() {
		return Objects.hash(crn);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		
		CourseDBElement other = (CourseDBElement) obj;
		return this.crn == other.crn;
	}

	@Override
	public String toString() {
		return "Course ID=" + courseID + ", CRN=" + crn + ", Credits=" + credits + ", Room number="
				+ roomNumber + ", Instructor=" + instructor;
	}

}
