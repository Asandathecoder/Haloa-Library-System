
import java.util.ArrayList;
import java.util.Scanner;

// Built by Asanda Sithole, Junior Java Developer.
// Demonstrates OOP, ArrayList, Loops, IF/ELSE, Methods,
// Scanner input and CRUD operations.

// ==========================================
// BOOK CLASS
// ==========================================

class Book {
    String title;
    String author;
    String isbn;
    boolean isAvailable;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    // Display book information
    public void displayInfo() {
        String status = isAvailable ? "Available" : "Borrowed";

        System.out.println(
            "Title: " + title +
            " | Author: " + author +
            " | ISBN: " + isbn +
            " | Available: " + status
        );
    }
}

// ==========================================
// LIBRARY CLASS
// ==========================================

class Library {

    ArrayList<Book> books = new ArrayList<>();

    // CREATE: Add a new book
    public void addBook(String title, String author, String isbn) {

        Book newBook = new Book(title, author, isbn);
        books.add(newBook);

        System.out.println("Book added successfully: " + title);
    }

    // READ: Display all books
    public void showAllBooks() {

        System.out.println("\n--- ALL BOOKS IN LIBRARY ---");

        if (books.isEmpty()) {
            System.out.println("No books found in the library.");
            return;
        }

        for (Book book : books) {
            book.displayInfo();
        }

        System.out.println("Total books: " + books.size());
    }

    // SEARCH: Find a book by title
    public Book findBookByTitle(String searchTitle) {

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(searchTitle)) {
                return book;
            }
        }

        return null;
    }

    // UPDATE: Borrow a book
    public void borrowBook(String title) {

        Book book = findBookByTitle(title);

        if (book == null) {
            System.out.println("Book not found: " + title);
            return;
        }

        if (book.isAvailable) {

            book.isAvailable = false;

            System.out.println(
                "You borrowed: " + book.title +
                ". Please return in 14 days."
            );

        } else {
            System.out.println(
                "Sorry bro, '" + book.title +
                "' is already borrowed by someone else."
            );
        }
    }

    // UPDATE: Return a book
    public void returnBook(String title) {

        Book book = findBookByTitle(title);

        if (book == null) {
            System.out.println("Book not found: " + title);
            return;
        }

        if (!book.isAvailable) {

            book.isAvailable = true;

            System.out.println(
                "Thank you! You returned: " + book.title
            );

        } else {
            System.out.println(
                "That book is already in the library. You did not borrow it."
            );
        }
    }

    // DELETE: Remove a book
    public void removeBook(String title) {

        Book book = findBookByTitle(title);

        if (book == null) {
            System.out.println("Book not found: " + title);
            return;
        }

        books.remove(book);

        System.out.println("Book removed: " + title);
    }

    // Display library statistics
    public void showStats() {

        int availableCount = 0;
        int borrowedCount = 0;

        for (Book book : books) {

            if (book.isAvailable) {
                availableCount++;
            } else {
                borrowedCount++;
            }
        }

        System.out.println("\n--- LIBRARY STATS ---");
        System.out.println("Total: " + books.size());
        System.out.println("Available: " + availableCount);
        System.out.println("Borrowed: " + borrowedCount);
    }
}

// ==========================================
// MAIN CLASS
// ==========================================

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Library myLibrary = new Library();

        // Preloaded books
        myLibrary.addBook(
            "Atomic Habits", "James Clear", "978-0735211292"
        );

        myLibrary.addBook(
            "Clean Code", "Robert Martin", "978-0132350884"
        );

        myLibrary.addBook(
            "Java for Beginners", "Asanda Sithole", "HALOA-001"
        );

        // Main menu loop
        while (true) {

            System.out.println("\n==============================");
            System.out.println("     HALOA LIBRARY SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add a new book");
            System.out.println("2. Show all books");
            System.out.println("3. Search for a book");
            System.out.println("4. Borrow a book");
            System.out.println("5. Return a book");
            System.out.println("6. Remove a book");
            System.out.println("7. Show library stats");
            System.out.println("8. Exit");

            System.out.print("Choose an option (1-8): ");

            String choiceInput = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(choiceInput);

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a number between 1 and 8, not text."
                );

                continue;
            }

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();

                    myLibrary.addBook(title, author, isbn);
                }

                case 2 -> myLibrary.showAllBooks();

                case 3 -> {
                    System.out.print("Enter title to search: ");
                    String searchTitle = scanner.nextLine();

                    Book found = myLibrary.findBookByTitle(searchTitle);

                    if (found != null) {

                        System.out.println("Found:");
                        found.displayInfo();

                    } else {

                        System.out.println("Book not found.");
                    }
                }

                case 4 -> {
                    System.out.print("Enter title to borrow: ");
                    String borrowTitle = scanner.nextLine();

                    myLibrary.borrowBook(borrowTitle);
                }

                case 5 -> {
                    System.out.print("Enter title to return: ");
                    String returnTitle = scanner.nextLine();

                    myLibrary.returnBook(returnTitle);
                }

                case 6 -> {
                    System.out.print("Enter title to remove: ");
                    String removeTitle = scanner.nextLine();

                    myLibrary.removeBook(removeTitle);
                }

                case 7 -> myLibrary.showStats();

                case 8 -> {
                    System.out.println(
                            "Thank you for using Haloa Library. Goodbye!"
                    );

                    scanner.close();

                    return;
                }

                default -> System.out.println(
                        "Invalid option. Please choose 1-8."
                    );
            }
        }
    }
}
