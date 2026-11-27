package T8_HashCode_Equals;

import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;

class Car{
	String model;
	int year;
	public Car(String model, int year) {
		super();
		this.model = model;
		this.year = year;
	}
	
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
		}
		if(obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Car c = (Car) obj; 
		return year == c.year && model.equals(c.model);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(model , year);
	}
	
	public String toString() {
		return "Car{model='" + model + "', year=" + year + "}";
		}
	
}

public class P2_Car {
	public static void main(String[] args) {
//		Car c = new Car("Devesh", 2007);
//		System.out.println(c);
//		Car c1 = new Car("Devesh", 2008);
//		System.out.println(c1);
//		
//		HashSet<Car> hs = new HashSet<Car>();
//		hs.add(c);
//		hs.add(c1);
//		System.out.println(hs);
		
			Scanner sc = new Scanner(System.in);
		// TODO: Read the number of cars (n)
		// TODO: Create a HashSet to store unique Car objects
		// TODO: Add Car objects to the HashSet and demonstrate correct behavior
		int n = sc.nextInt();
		sc.nextLine();

		HashSet<Car> set = new HashSet<>();

		for(int i=0; i<n; i++) {
			String model = sc.next();
			int year = sc.nextInt();
	
			Car car = new Car(model, year);
			set.add(car);
		}

		System.out.println("Unique cars in the HashSet:");
		for (Car car : set) {
			System.out.println(car);
		}
		sc.close();
	}
}
