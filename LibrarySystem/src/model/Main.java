package model;

import service.Library;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.addBook(new Book(1, "Clean Code", "Robert Martin", "Tech", 550));
        lib.addBook(new Book(2, "The Alchemist", "Paulo Coelho", "Fiction", 300));
        lib.addBook(new Book(3, "Effective Java", "Joshua Bloch", "Tech", 650));
        lib.addBook(new Book(4, "No Longer Human", "Osamu Dazai", "Fiction", 299));
        lib.addBook(new Book(2, "Duplicate", "Nobody", "Fiction", 100)); // same id: rejected

        System.out.println("--- All books ---");
        lib.listBooks();

        System.out.println("--- Find book 2 ---");
        System.out.println(lib.findBook(2));

        System.out.println("--- Categories ---");
        lib.printCategories();

        System.out.println("--- Members ---");
        lib.addMember(new Member(1, "Asha"));
        lib.addMember(new Member(2, "Ravi"));
        lib.listMembers();

        System.out.println("--- Issue and return ---");
        lib.issueBook(1);
        lib.issueBook(1);
        lib.issueBook(99);
        lib.returnBook(1);
        lib.returnBook(1);

        System.out.println("--- Search ---");
        lib.searchByAuthor("martin");
        lib.searchByAuthor("xyz");
        lib.searchByCategory("fiction");

        System.out.println("--- Books per category ---");
        lib.countBooksPerCategory();

        System.out.println("--- Remove ---");
        lib.removeBook(3);
        lib.removeBook(3);
        lib.listBooks();
    }
}