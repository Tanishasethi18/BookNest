
package model;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String subject;
    private int semester;
    private int ownerStudentId;
    private String status;

    public Book(int bookId, String title, String author,
                String subject, int semester,
                int ownerStudentId) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.subject = subject;
        this.semester = semester;
        this.ownerStudentId = ownerStudentId;
        this.status = "AVAILABLE";
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getSubject() {
        return subject;
    }

    public int getSemester() {
        return semester;
    }

    public int getOwnerStudentId() {
        return ownerStudentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
