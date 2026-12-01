package model;

import service.Library;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Library lib = new Library();
        lib.addBook(new Book(1, "Clean Code", "Robert Martin", "Tech", 550));
        lib.addBook(new Book(2, "The Alchemist", "Paulo Coelho", "Fiction", 300));
        lib.addBook(new Book(3, "Effective Java", "Joshua Bloch", "Tech", 650));
        lib.addBook(new Book(4, "Duplicate", "Nobody", "Fiction", 100));
        lib.addBook(new Book(5, "No longer Human", "Osamu Dazai", "Fiction", 299));
        lib.addBook(new Book(6, "A Brief History of Time", "Stephen Hawkings", "Science", 450));
        lib.listBooks();
        
        System.out.println(lib.findBook(2));   
        lib.printCategories(); 
        
        lib.issueBook(1);     
        lib.issueBook(1);     
        lib.issueBook(99);    
        lib.returnBook(1);    
        lib.listBooks();
        
        lib.addMember(new Member(1, "Asha"));
        lib.addMember(new Member(2, "Ravi"));
        lib.listMembers();
	}
	
	
}
