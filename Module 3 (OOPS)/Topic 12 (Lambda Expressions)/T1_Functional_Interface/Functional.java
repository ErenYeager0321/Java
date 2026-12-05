package T1_Functional_Interface;
/*
Q6. What is a Functional Interface?
A Functional Interface is an interface that contains exactly one abstract method.
It is also called SAM (Single Abstract Method) Interface.

* Functional Interface Means A interface 
which Have Only 1 Public Abstract Method , if theres 2 it will show 
error without annotation(@) we can have 2 or more methods Which Is Normal Interface. 

*Funactional Interface Allows only 1 Method , We dont need to tell the 
	 name bcz thers only 1 method exists

*/
@FunctionalInterface
 interface Functional1 { 
	void greet();
//	void greet1();
}

//class main {
//	public static void main(String[] args) {
//		Functional f = new Functional() {
//			@Override
//			public void greet() {
//				System.out.println("Hello");
//			}
//		};
//		f.greet();
//	}
//}