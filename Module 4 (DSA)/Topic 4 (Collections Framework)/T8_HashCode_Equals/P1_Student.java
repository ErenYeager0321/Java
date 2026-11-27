package T8_HashCode_Equals;

import java.util.HashSet;
import java.util.Objects;

class Student {
	int roll;
	String name;
	void introduce() {
		System.out.println("Hello My Name Is "+name+" And My Roll No. Is "+roll+" And I am A 3rd Year Student Of CSIT Department");
	}
	
	@Override
	public boolean equals(Object obj) {
	if (this == obj) {
		return true;
	}
	if (obj == null || /*getClass is a library */getClass() != obj.getClass()) {
		return false;
	}
	Student s = (Student) obj;// DownCasting
//	return roll == s.roll && name.equals(s.name);
	return roll == s.roll && name == s.name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, roll);// here object is util object
	}
}

public class P1_Student {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.roll = 80; s1.name = "Devesh";
		s1.introduce();
		
		Student s2 = new Student();
		s2.roll = 61; s2.name = "Anuradha";
		s2.introduce();
		
		HashSet<Student> hs = new HashSet<Student>();
		hs.add(s1);
		hs.add(s2);
		System.out.println(hs);
	}
}
