package T2_IS_A_RelationShip;

public class Car {
	String brand;
	int cost;
	public Car(String brand, int cost) {
		super();
		this.brand = brand;
		this.cost = cost;
	}
	//Comp
	Engine engine = new Engine("Diesel", 200);
	
}
