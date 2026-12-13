
package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import model.Book;
import util.DBConnection;

public class BookRepository {

    // Add a book to MySQL
    public int addBook(Book book) {

        String sql = "INSERT INTO books " +
                "(title, author, subject, semester, owner_student_id, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection unavailable.");
            }

            try (PreparedStatement ps = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, book.getTitle());
                ps.setString(2, book.getAuthor());
                ps.setString(3, book.getSubject());
                ps.setInt(4, book.getSemester());
                ps.setInt(5, book.getOwnerStudentId());
                ps.setString(6, book.getStatus());

                ps.executeUpdate();

                // Get automatically generated Book ID
                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error adding book: " + e.getMessage(), e);
        }

        return -1;
    }

    // Get all books from MySQL
    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection unavailable.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Book book = new Book(
                            rs.getInt("book_id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("subject"),
                            rs.getInt("semester"),
                            rs.getInt("owner_student_id")
                    );

                    book.setStatus(rs.getString("status"));

                    books.add(book);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error retrieving books: " + e.getMessage(), e);
        }

        return books;
    }

    // Find a book using its ID
    public Book findById(int bookId) {

        String sql = "SELECT * FROM books WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection unavailable.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, bookId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        Book book = new Book(
                                rs.getInt("book_id"),
                                rs.getString("title"),
                                rs.getString("author"),
                                rs.getString("subject"),
                                rs.getInt("semester"),
                                rs.getInt("owner_student_id")
                        );

                        book.setStatus(rs.getString("status"));

                        return book;
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error finding book: " + e.getMessage(), e);
        }

        return null;
    }

    // Update book status
    public boolean updateBookStatus(int bookId, String status) {

        String sql = "UPDATE books SET status = ? WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, bookId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

// Edit book details
public boolean updateBook(Book book, int ownerStudentId) {

    String sql = "UPDATE books SET title = ?, author = ?, " +
            "subject = ?, semester = ? " +
            "WHERE book_id = ? AND owner_student_id = ? " +
            "AND status = 'AVAILABLE'";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, book.getTitle());
        ps.setString(2, book.getAuthor());
        ps.setString(3, book.getSubject());
        ps.setInt(4, book.getSemester());
        ps.setInt(5, book.getBookId());
        ps.setInt(6, ownerStudentId);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error updating book: " + e.getMessage(), e);
    }
}

    // Delete a book
    public boolean deleteBook(int bookId, int ownerStudentId) {

        String sql = "DELETE FROM books WHERE book_id = ? " +
                "AND owner_student_id = ? " +
                "AND status = 'AVAILABLE' " +
                "AND NOT EXISTS (SELECT 1 FROM exchange_requests " +
                "WHERE exchange_requests.book_id = books.book_id)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.setInt(2, ownerStudentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error deleting book: " + e.getMessage(), e);
        }
    }


}
