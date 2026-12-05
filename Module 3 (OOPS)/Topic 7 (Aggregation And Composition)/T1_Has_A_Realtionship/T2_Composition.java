package T1_Has_A_Realtionship;
/*
 *2. Composition in Java
Composition is a strong HAS-A relationship between two classes, where one 
class owns another object, and the contained object's lifecycle depends on 
the owner.(bcz we cant create Obj In Main Method , We Creating Obj Inside the class).
In simple words, one object is responsible for creating and managing another object.
 
class Room {
    void display() {
        System.out.println("Room exists");
    }
}
class House {
    Room room;
    House() {
        room = new Room();
    }
    void display() {
        room.display();
    }
}
public class Main {
    public static void main(String[] args) {
        House h = new House();
        h.display();
    }
}
 */
class Book1 {
	Chapter chapter = new Chapter();
}

class Chapter {
	String title;
	String content;
}

public class T2_Composition {
	public static void main(String[] args) {

		// Create a book and add the chapter
		Book1 myBook = new Book1();
		myBook.chapter.title = "Introduction to Java";
		myBook.chapter.content = "Java is a high-level programming language...";

		// Read the chapter
		System.out.println("Reading Chapter: " + myBook.chapter.title);
		System.out.println("Content: " + myBook.chapter.content);
		}
}
