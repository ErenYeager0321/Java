package Static_4Block;

public class Block1 {
	static {
		System.out.println("Hello");
	}
	static{
		System.out.println("Welcome");
		System.out.println("To");
	}
	
	//Means Kodnest will print right here after upper static 
	
		{
		System.out.println("Technologies");
		}
	    {
		System.out.println("PVT");
	    }
		{
		System.out.println("LTD");
		}
		public static void main(String[] args) {
			System.out.println("KODNEST");//Bcz of that KODNEST will print right after the last static
		new Block1();//Instance blocks Called Only when object is created
		//Jaise hi object create hoga, Java saare non-static blocks ko top-to-bottom execute karega.
		}
}
