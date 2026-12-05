package Practice;

class Heart{
	String color;
	int weight;
	public Heart( String color , int weight) {
		super();
		this.color = color;
		this.weight = weight;
		
	}
	
}

class Brain{
	String color;
	int weight;
	public Brain( String color , int weight) {
		super();
		this.color = color;
		this.weight = weight;
		
	}
}

class Human{
	String name;
	int age;
	public Human(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	// Composition
	Heart heart = new Heart("Subaru Heart", 1);
	Brain brain = new Brain("Subaru Brain" , 1);
	

}

public class P5_Human {
	public static void main(String[] args) {
	Human human =  new Human("Subaru", 400);
	System.out.println("Human Details : "+human.name +" "+ human.age);
	System.out.println("Heart Details : "+human.heart.color+" "+human.heart.weight);
	System.out.println("Brain Details : "+human.brain.color+" "+human.brain.weight);
	}
}


