
package service;

import model.Book;
import model.ExchangeRequest;
import repository.BookRepository;
import repository.ExchangeRequestRepository;
public class ExchangeRequestService {
    
    private ExchangeRequestRepository requestRepository;
    private BookService bookService;
    private BookRepository bookRepository = new BookRepository();

    public ExchangeRequestService(BookService bookService) {
        this.bookService = bookService;
        this.requestRepository = new ExchangeRequestRepository();
    }

    // Send exchange request
    public String sendRequest(int bookId, int requesterStudentId) {

        Book book = bookService.findBookById(bookId);

        if (book == null) {
            return "Book not found.";
        }

        if (book.getOwnerStudentId() == requesterStudentId) {
            return "You cannot request your own book.";
        }

        if (!book.getStatus().equals("AVAILABLE")) {
            return "This book is not available.";
        }

        for (ExchangeRequest request : requestRepository.getAllRequests()) {

            if (request.getBookId() == bookId &&
                request.getRequesterStudentId() == requesterStudentId &&
                request.getStatus().equals("PENDING")) {

                return "You have already requested this book.";
            }
        }

        // MySQL will generate request ID
        ExchangeRequest request = new ExchangeRequest(
                0,
                bookId,
                requesterStudentId,
                book.getOwnerStudentId()
        );

        int requestId = requestRepository.addRequest(request);

        if (requestId == -1) {
            return "Failed to send exchange request.";
        }

        return "Exchange request sent successfully! Request ID: "
                + requestId;
    }

    // View exchange requests
    public void viewRequests(int studentId) {

        System.out.println("\n========== SENT REQUESTS ==========");

        var sentRequests =
                requestRepository.getRequestsByRequester(studentId);

        if (sentRequests.isEmpty()) {
            System.out.println("You have not sent any requests.");
        } else {
            for (ExchangeRequest request : sentRequests) {
                System.out.println("Request ID: " + request.getRequestId());
                System.out.println("Book ID: " + request.getBookId());
                System.out.println("Owner ID: " + request.getOwnerStudentId());
                System.out.println("Status: " + request.getStatus());
                System.out.println("--------------------------------");
            }
        }

        System.out.println("\n========== RECEIVED REQUESTS ==========");

        var receivedRequests =
                requestRepository.getRequestsByOwner(studentId);

        if (receivedRequests.isEmpty()) {
            System.out.println("You have not received any requests.");
        } else {
            for (ExchangeRequest request : receivedRequests) {
                System.out.println("Request ID: " + request.getRequestId());
                System.out.println("Book ID: " + request.getBookId());
                System.out.println("Requester ID: " + request.getRequesterStudentId());
                System.out.println("Status: " + request.getStatus());
                System.out.println("--------------------------------");
            }
        }
    }

    // Accept exchange request
    public String acceptRequest(int requestId, int ownerStudentId) {

        ExchangeRequest request = requestRepository.findById(requestId);

        if (request == null) {
            return "Request not found.";
        }

        if (request.getOwnerStudentId() != ownerStudentId) {
            return "You cannot accept this request.";
        }

        if (!request.getStatus().equals("PENDING")) {
            return "Request is already processed.";
        }

        Book book = bookService.findBookById(request.getBookId());

        if (book == null || !book.getStatus().equals("AVAILABLE")) {
            return "Book is not available.";
        }

        if (!requestRepository.updateStatus(requestId, "ACCEPTED")) {
            return "Failed to accept request.";
        }

        bookRepository.updateBookStatus(request.getBookId(), "EXCHANGED");

        requestRepository.rejectOtherRequests(
                request.getBookId(), requestId
        );

        return "Request accepted successfully!";
    }

    // Reject exchange request
    public String rejectRequest(int requestId, int ownerStudentId) {

        ExchangeRequest request = requestRepository.findById(requestId);

        if (request == null) {
            return "Request not found.";
        }

        if (request.getOwnerStudentId() != ownerStudentId) {
            return "You cannot reject this request.";
        }

        if (!request.getStatus().equals("PENDING")) {
            return "Request is already processed.";
        }

        if (!requestRepository.updateStatus(requestId, "REJECTED")) {
            return "Failed to reject request.";
        }

        return "Request rejected successfully!";
    }

}
