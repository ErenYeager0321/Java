package Practice;
  // Aggregation
class Book {
	String title;
	String author;
	
	void displayBookDetails() {
		System.out.println("Book: " + title);
		System.out.println("Author: " + author);
	}
}
	
class Library {
	Book libraryBook; //Aggregation Book ref; ,  we can call in main method by Library.libraryBook = Book
	
	void addBook(Book newBook) {
		libraryBook = newBook;
	}
	
	void showBook() {
		libraryBook.displayBookDetails();
	}
}

public class P1_Library_Management {
	public static void main(String[] args) {
//		Book myFavoriteBook = new Book();
//		myFavoriteBook.title = "1984";
//		myFavoriteBook.author = "George Orwell";

		Library cityLibrary = new Library();
//		cityLibrary.addBook(myFavoriteBook);
		Book book = new Book()
;		cityLibrary.libraryBook = book;
		cityLibrary.libraryBook.title="Rezero";
		cityLibrary.libraryBook.author ="Subaru";
		cityLibrary.libraryBook.displayBookDetails();
		
//		cityLibrary.showBook();
		}
}
