package T1_UpCasting;

class Device {
	public void poweron() {
		System.out.println("Device is powered on.");
	}
}

class Smartphone extends Device {
	public void poweron() {
		System.out.println("Smartphone is powered on with a touch screen interface.");
	}
}

public class P1_ElectronicDevice {
 public static void main(String[] args) {
	Device d = new Smartphone();//UpCasting
	d.poweron();
 }
}
