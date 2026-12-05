package T7_This_Constructor_Chaining;

class Course {
	String courseName;
	String courseCode;
	int enrollmentLimit;
	
	public Course(String courseName) {// 1First Obj Came Here
		this(courseName, "UNSET", 100);// Saw Coursename unset so skip the 2nd Cosn and goes to 3rd one
	}
	
	public Course(String courseName, String courseCode) {//2
		this(courseName, courseCode, 100);//2
	}
	
	public Course(String courseName, String courseCode, int enrollmentLimit) {// 1 , 2 , 3rd uses only this one
		this.courseName = courseName;
		this.courseCode = courseCode;
		this.enrollmentLimit = enrollmentLimit;
	}
	
	public void displayCourseInfo() {
		System.out.println("Course Name: " + courseName);
		System.out.println("Course Code: " + courseCode);
		System.out.println("Enrollment Limit: " + enrollmentLimit);
	}
}

public class P1_Course_Registration {
	public static void main(String[] args) {
		Course course1 = new Course("Introduction to Java");
		Course course2 = new Course("Advanced Java", "JAVA102");
		Course course3 = new Course("Data Structures", "COMPSCI303", 30);
		
		course1.displayCourseInfo();
		course2.displayCourseInfo();
		course3.displayCourseInfo();
	}
}