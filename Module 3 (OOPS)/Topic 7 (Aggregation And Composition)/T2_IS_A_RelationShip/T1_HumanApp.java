package T2_IS_A_RelationShip;

public class T1_HumanApp {
		public static void main(String[] args) {
//		Human human =  new Human("Subaru", 400);
//		System.out.println("Human Details : "+human.name +" "+ human.age);
//		System.out.println("Heart Details : "+human.heart.color+" "+human.heart.weight);
//		System.out.println("Brain Details : "+human.brain.color+" "+human.brain.weight);
		
		Student student = new Student(80);
		Book book = new Book("Rezero", "Subaru");
		Car car = new Car("BMW", 4500000);
		
		student.ref1 = book;
		student.ref2 = car;
		
		System.out.println("Student Details : "+student.name+" "+student.age);
		System.out.println("Student Heart : "+student.heart.color+" "+student.heart.weight);
		System.out.println("Student Brain : "+student.brain.color+" "+student.brain.weight);
		
		System.out.println();
		
		System.out.println("Book Details : "+student.ref1.bookname+" "+student.ref1.authour);
		System.out.println("Car Details : "+student.ref2.brand+" "+student.ref2.cost);
		System.out.println("Engine Details : "+student.ref2.engine.fueltype+" "+student.ref2.engine.BHP);
		}
}
