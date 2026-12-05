package T1_Interface_Practice;

interface Home {
	void turnon();
	void turnoff();
}

class SmartLight implements Home {
	public void turnon() {
		System.out.println("Smart light turns on with adjustable brightness");
	}
	public void turnoff() {
		System.out.println("Smart light turns off");
	}
}

class SmartSecurity implements Home {
	public void turnon() {
		System.out.println("Security system armed");
	}
	public void turnoff() {
		System.out.println("Security system disarmed");
	}
}

public class P2_Home1{
	public static void main(String[] args) {
		Home(new SmartLight());
		Home(new SmartSecurity());
	}
	public static void Home(Home sd) {
			sd.turnoff();
			sd.turnoff();
	}
}
