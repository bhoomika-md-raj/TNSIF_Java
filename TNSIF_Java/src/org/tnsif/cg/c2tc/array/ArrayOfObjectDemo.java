package org.tnsif.cg.c2tc.array;

class Book
{
	String title;
	String author;
	double price;
	
	public Book(String title, String author, double price) {
		this.title = title;
		this.author = author;
		this.price = price;
	}
	
	void display()
	{
		System.out.println("Title : " + title + "-> Author :  " + author + "-> Price : "+ price);
	}
	
}

public class ArrayOfObjectDemo {

	public static void main(String[] args) {
		//Book books = new Book(); normal way of creating object
		// to create object for array , we need to mention []
		
		Book[] books = new Book[3];
		
		//by declaring new keyword we can create object 
		
		books[0] = new Book("Java ", "Vishnu ", 1000);
		books[1] = new Book("Java ", "Indhu ", 5000);
		books[2] = new Book("Java ", "Anusha ", 2500);

		for(Book book : books)
			book.display();
	}

}
