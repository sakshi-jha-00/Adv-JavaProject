package service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import model.Book;
import model.Member;

public class Library {
    private Map<Integer, Member> members = new LinkedHashMap<>();
    private List<Book> books = new ArrayList<>();           
    private Map<Integer, Book> bookById = new HashMap<>();   
    private Set<String> categories = new HashSet<>();        

    public void addBook(Book b) {
        if (bookById.containsKey(b.getId())) {
            System.out.println("A book with this id already exists.");
            return;
        }
        books.add(b);
        bookById.put(b.getId(), b);
        categories.add(b.getCategory());
    }

    public void listBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }
    
    public Book findBook(int id) {
    	return bookById.get(id);
    }
    
    public void printCategories() {
    	for(String c : categories) {
    		System.out.println(c);
    	}
    }
    
    public void issueBook(int id) {
        Book b = findBook(id);                      // look it up in the Map
        if (b == null) {
            System.out.println("No book with id " + id);
        } else if (!b.isAvailable()) {
            System.out.println("Already issued: " + b.getTitle());
        } else {
            b.setAvailable(false);                  // mark it as issued
            System.out.println("Issued: " + b.getTitle());
        }
    }

    public void returnBook(int id) {
        Book b = findBook(id);
        if (b == null) {
            System.out.println("No book with id " + id);
        } else if (b.isAvailable()) {
            System.out.println("This book was not issued: " + b.getTitle());
        } else {
            b.setAvailable(true);                   // back on the shelf
            System.out.println("Returned: " + b.getTitle());
        }
    }
    
    public void addMember(Member m) {
        if (members.containsKey(m.getId())) {
            System.out.println("A member with this id already exists.");
            return;
        }
        members.put(m.getId(), m);
    }

    public void listMembers() {
        for (Member m : members.values()) {
            System.out.println(m);
        }
           
    }
                    
}
