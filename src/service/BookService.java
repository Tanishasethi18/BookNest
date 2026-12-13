
package service;

import java.util.List;

import model.Book;
import repository.BookRepository;

public class BookService {

    private BookRepository bookRepository;

    public BookService() {
        bookRepository = new BookRepository();
    }

    // Add a new book
    public String addBook(String title, String author,
                          String subject, int semester,
                          int ownerStudentId) {

        if (title == null || title.trim().isEmpty()) {
            return "Book title cannot be empty.";
        }

        if (author == null || author.trim().isEmpty()) {
            return "Author name cannot be empty.";
        }

        if (subject == null || subject.trim().isEmpty()) {
            return "Subject cannot be empty.";
        }

        if (semester < 1 || semester > 8) {
            return "Please enter a valid semester (1-8).";
        }

        Book book = new Book(
                0,
                title.trim(),
                author.trim(),
                subject.trim(),
                semester,
                ownerStudentId
        );

        int bookId = bookRepository.addBook(book);

        if (bookId == -1) {
            return "Book could not be added.";
        }

        return "Book added successfully! Your Book ID is: " + bookId;
    }
    // View all books
public void viewAllBooks() {

    List<Book> books = bookRepository.getAllBooks();

    if (books.isEmpty()) {
        System.out.println("\nNo books have been added yet.");
        return;
    }

    System.out.println("\n========== ALL AVAILABLE BOOKS ==========");

    for (Book book : books) {
        displayBook(book);
    }
}

    // Search by title
    public void searchByTitle(String title) {

        boolean found = false;

        for (Book book : bookRepository.getAllBooks()) {

            if (book.getTitle().toLowerCase()
                    .contains(title.toLowerCase())) {

                displayBook(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found with this title.");
        }
    }

    // Search by author
    public void searchByAuthor(String author) {

        boolean found = false;

        for (Book book : bookRepository.getAllBooks()) {

            if (book.getAuthor().toLowerCase()
                    .contains(author.toLowerCase())) {

                displayBook(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found by this author.");
        }
    }

    // Search by subject
    public void searchBySubject(String subject) {

        boolean found = false;

        for (Book book : bookRepository.getAllBooks()) {

            if (book.getSubject().toLowerCase()
                    .contains(subject.toLowerCase())) {

                displayBook(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for this subject.");
        }
    }

    // Search by semester
    public void searchBySemester(int semester) {

        boolean found = false;

        for (Book book : bookRepository.getAllBooks()) {

            if (book.getSemester() == semester) {

                displayBook(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for this semester.");
        }
    }

// Edit book details
public String editBook(int bookId, String title,
                       String author, String subject,
                       int semester, int studentId) {

    Book book = bookRepository.findById(bookId);

    if (book == null) {
        return "Book not found.";
    }

    if (book.getOwnerStudentId() != studentId) {
        return "You can only edit your own books.";
    }

    if (!book.getStatus().equalsIgnoreCase("AVAILABLE")) {
        return "Only available books can be edited.";
    }

    if (title == null || title.trim().isEmpty() ||
        author == null || author.trim().isEmpty() ||
        subject == null || subject.trim().isEmpty()) {
        return "Book details cannot be empty.";
    }

    if (semester < 1 || semester > 8) {
        return "Invalid semester. Enter 1-8.";
    }

    book = new Book(bookId, title.trim(), author.trim(),
                    subject.trim(), semester, studentId);

    boolean updated = bookRepository.updateBook(book, studentId);

    if (updated) {
        return "Book details updated successfully!";
    }

    return "Book could not be updated.";
}

    // Delete a book
    public String deleteBook(int bookId, int studentId) {

        Book book = bookRepository.findById(bookId);

        if (book == null) {
            return "Book not found.";
        }

        if (book.getOwnerStudentId() != studentId) {
            return "You can only delete your own books.";
        }

        if (!book.getStatus().equalsIgnoreCase("AVAILABLE")) {
            return "Only available books can be deleted.";
        }

        boolean deleted = bookRepository.deleteBook(bookId, studentId);

        if (deleted) {
            return "Book deleted successfully!";
        }

        return "Book cannot be deleted because exchange requests exist.";
    }
    public List<Book> getMyBooks(int studentId) {

    List<Book> myBooks = new java.util.ArrayList<>();

    for (Book book : bookRepository.getAllBooks()) {
        if (book.getOwnerStudentId() == studentId) {
            myBooks.add(book);
        }
    }

    return myBooks;
}
    // Display book details
    private void displayBook(Book book) {

        System.out.println("\n-----------------------------------");
        System.out.println("Book ID: " + book.getBookId());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Subject: " + book.getSubject());
        System.out.println("Semester: " + book.getSemester());
        System.out.println("Owner Student ID: " + book.getOwnerStudentId());
        System.out.println("Status: " + book.getStatus());
        System.out.println("-----------------------------------");
    }

    // Find book using ID
    public Book findBookById(int bookId) {
        return bookRepository.findById(bookId);
    }
}
