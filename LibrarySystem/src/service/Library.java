package service;

import java.util.*;
import model.Book;
import model.Member;

public class Library {
    private List<Book> books = new ArrayList<>();                 // List: all books, in order added
    private Map<Integer, Book> bookById = new HashMap<>();         // Map: find a book by its id
    private Set<String> categories = new HashSet<>();              // Set: each category only once
    private Map<Integer, Member> members = new LinkedHashMap<>();  // Map: members, in joining order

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
        for (String c : categories) {
            System.out.println(c);
        }
    }

    public void issueBook(int id) {
        Book b = findBook(id);
        if (b == null) {
            System.out.println("No book with id " + id);
        } else if (!b.isAvailable()) {
            System.out.println("Already issued: " + b.getTitle());
        } else {
            b.setAvailable(false);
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
            b.setAvailable(true);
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

    public void searchByAuthor(String name) {
        boolean found = false;
        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found for author: " + name);
        }
    }

    public void searchByCategory(String category) {
        boolean found = false;
        for (Book b : books) {
            if (b.getCategory().equalsIgnoreCase(category)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found in category: " + category);
        }
    }

    public void countBooksPerCategory() {
        Map<String, Integer> counts = new HashMap<>();
        for (Book b : books) {
            String c = b.getCategory();
            if (counts.containsKey(c)) {
                counts.put(c, counts.get(c) + 1);
            } else {
                counts.put(c, 1);
            }
        }
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }

    public void removeBook(int id) {
        Book b = bookById.remove(id);
        if (b == null) {
            System.out.println("No book with id " + id);
            return;
        }
        books.remove(b);
        System.out.println("Removed: " + b.getTitle());
    }
}