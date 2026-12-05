package Object_Creation;

public class FanApp {
	public static void main(String[] args) {
		Fan f1 = new Fan(5, "Crompton");
		System.out.println(f1.noOfwings +" "+f1.brand);
	
		Fan f2 = new Fan();//we created a constructor for null so it will use here
		System.out.println(f2.noOfwings +" "+f2.brand);
		
		Fan f3 = new Fan(5);
		System.out.println(f3.noOfwings +" "+f3.brand);
	}
}
