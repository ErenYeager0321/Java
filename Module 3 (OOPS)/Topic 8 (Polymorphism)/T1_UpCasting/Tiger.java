package T1_UpCasting;

public class Tiger extends Animal {
	@Override
	void eat() {
		System.out.println("Tiger Is Hunting And Eating");
	}
	// Child Specific Method
	void run() {
		System.out.println("Tiger Is Running");
	}
}
