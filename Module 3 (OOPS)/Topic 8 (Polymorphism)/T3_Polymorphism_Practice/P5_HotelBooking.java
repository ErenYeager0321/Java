package T3_Polymorphism_Practice;

class Room {
	public void book() {
	System.out.println("Room booking is confirmed!");
	}
	public void checkIn() {
	System.out.println("Guest checked into the room!");
	}
	public void checkOut() {
	System.out.println("Guest checked out of the room!");
	}
}

public class P5_HotelBooking {
	public static void main(String[] args) {
		Hotel(new Room());	
	}
	public static void Hotel(Room m) {
		m.book();
		m.checkIn();
		m.checkOut();
	}
}
