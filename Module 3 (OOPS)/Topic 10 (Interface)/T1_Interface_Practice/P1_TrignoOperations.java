package T1_Interface_Practice;
/*
 * The class *Math contains methods for performing basic numeric operations 
 * such as the elementary exponential, logarithm, square root, and 
 * trigonometric functions.
 */
public interface P1_TrignoOperations {// This Code Is As Interface Not Class SO We Cant Run This , Thats Why Its All Highlighted And Its Copied Class Is Created
	double sin(int a);
	double cos(int b);
	double tan(int c);
	double cot(int d);
}

class Operation1 implements P1_TrignoOperations {

    public double sin(int a) {
        return Math.sin(Math.toRadians(a));
    }

    public double cos(int b) {
        return Math.cos(Math.toRadians(b));
    }

    public double tan(int c) {
        return Math.tan(Math.toRadians(c));
    }

    public double cot(int d) {
        return 1.0 / Math.tan(Math.toRadians(d));
    }
}

class TrignoOperations	 {
    public static void main(String[] args) {

        P1_TrignoOperations ref = new Operation1();

        System.out.println("Sin: " + ref.sin(90));
        System.out.println("Cos: " + ref.cos(90));
        System.out.println("Tan: " + ref.tan(45));
        System.out.println("Cot: " + ref.cot(45));
    }
}