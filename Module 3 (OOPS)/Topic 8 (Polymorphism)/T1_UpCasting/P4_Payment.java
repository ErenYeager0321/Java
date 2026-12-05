package T1_UpCasting;

class PaymentApp {
void pay() {
System.out.println("Pay to buy!");
}
}

class Upi extends PaymentApp {
void pay() {
System.out.println("Pay using UPI app!");
}
}

class Wallet extends PaymentApp {
void pay() {
System.out.println("Pay using online wallet!");
}
}

class Card extends PaymentApp {
void pay() {
System.out.println("Pay using card!");
}
}

public class P4_Payment {
	public static void main(String[] args) {
		PaymentApp Upi = new Upi();
		PaymentApp Wallet = new Wallet();
		PaymentApp Card = new Card();
		
		Upi.pay();
		Wallet.pay();
		Card.pay();
	}
}
