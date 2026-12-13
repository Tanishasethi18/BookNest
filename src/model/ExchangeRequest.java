
package model;

public class ExchangeRequest {

    private int requestId;
    private int bookId;
    private int requesterStudentId;
    private int ownerStudentId;
    private String status;

    // Constructor
    public ExchangeRequest(int requestId, int bookId,
                           int requesterStudentId,
                           int ownerStudentId) {

        this.requestId = requestId;
        this.bookId = bookId;
        this.requesterStudentId = requesterStudentId;
        this.ownerStudentId = ownerStudentId;
        this.status = "PENDING";
    }

    // Getters
    public int getRequestId() {
        return requestId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getRequesterStudentId() {
        return requesterStudentId;
    }

    public int getOwnerStudentId() {
        return ownerStudentId;
    }

    public String getStatus() {
        return status;
    }

    // Update request status
    public void setStatus(String status) {
        this.status = status;
    }
}
