package T1_Has_A_Realtionship;

public class Mobile {
	String brand;
	int cost;
	public Mobile(String brand, int cost) {
		super();
		this.brand = brand;
		this.cost = cost;
	}
	//Aggregation
	Charger ref;//Other Class Object, Thats Aggregation
	//Composition
	Os Os = new Os("Android" , 16);// Creating Obj of a class in another classs is composition
	
}
