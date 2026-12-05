package T2_IS_A_RelationShip;

public class Human {
	String name;
	int age;
	public Human(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	// Composition
	Heart heart = new Heart("Shaula Heart", 1);
	Brain brain = new Brain("Shaula Brain" , 1);
}
