
import java.util.Scanner;
import service.StudentService;
import service.BookService;
import service.ExchangeRequestService;
import model.Student;


public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentService studentService = new StudentService();
    static Student currentStudent = null;
    static BookService bookService = new BookService();
    static ExchangeRequestService exchangeRequestService =
        new ExchangeRequestService(bookService);

    public static void main(String[] args) {

        showWelcomeScreen();

        while (true) {

            showMenu();

            System.out.print("\nEnter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    registerStudent();
                    break;

                case "2":
                    showAbout();
                    break;
                case "3":
                    loginStudent();
                    break;

                case "4":
                    logoutStudent();
                    break;    
                case "5":
                    addBook();
                    break;
                case "6":
                     bookService.viewAllBooks();
                    break; 
                case "7":
                    searchBooks();
                    break;
                case "8":
                    sendExchangeRequest();
                    break; 
                case "9":
                if (currentStudent == null) {
                    System.out.println("\nPlease login first to view exchange requests.");
                } else {
                    exchangeRequestService.viewRequests(
                    currentStudent.getStudentId()
                    );
                }
                    break; 
                 case "10":
                    acceptExchangeRequest();
                    break; 
                case "11":
                    rejectExchangeRequest();
                    break; 
                case "12":
                    editBookDetails();
                    break;  
                case "13":
                    deleteBookDetails();
                break; 
                case "14":
                    showMyProfile();
                break;                         
                case "0":
                    System.out.println("\nThank you for visiting BookNest!");
                    System.out.println("Happy reading. See you again!");
                    return;
  

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void showWelcomeScreen() {

        System.out.println();
        System.out.println("==================================================");
        System.out.println("                 WELCOME TO");
        System.out.println("                  BOOKNEST");
        System.out.println("       A little space for books to find new homes.");
        System.out.println("==================================================");
        System.out.println("          DISCOVER | SHARE | EXCHANGE");
        System.out.println("==================================================");
    }

   public static void showMenu() {

    System.out.println("\n---------------- MAIN MENU ----------------");
    System.out.println("1. Student Registration");
    System.out.println("2. About BookNest");
    System.out.println("3. Student Login");
    System.out.println("4. Student Logout");
    System.out.println("5. Add a Book");
    System.out.println("6. View All Books");
    System.out.println("7. Search Books");
    System.out.println("8. Send Exchange Request");
    System.out.println("9. View Exchange Requests");
    System.out.println("10. Accept Exchange Request");
    System.out.println("11. Reject Exchange Request");
    System.out.println("12. Edit Book Details");
    System.out.println("13. Delete Book");
    System.out.println("14. My Profile");
    System.out.println("0. Exit");
    System.out.println("-------------------------------------------");
}

    public static void registerStudent() {

        System.out.println("\n========== STUDENT REGISTRATION ==========");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Create your password: ");
        String password = sc.nextLine();

        String result = studentService.registerStudent(
            name, email, password
        );

        System.out.println("\n" + result);
    }

    public static void showAbout() {

        System.out.println("\nABOUT BOOKNEST");
        System.out.println("BookNest is a student-to-student book exchange system.");
        System.out.println("Students can share books and discover books listed");
        System.out.println("by other students.");
    }
    public static void loginStudent() {

    if (currentStudent != null) {
        System.out.println("You are already logged in!");
        return;
    }

    System.out.println("\n========== STUDENT LOGIN ==========");

    System.out.print("Enter your email: ");
    String email = sc.nextLine();

    System.out.print("Enter your password: ");
    String password = sc.nextLine();

    Student student = studentService.loginStudent(email, password);

    if (student != null) {
        currentStudent = student;

        System.out.println("\nLogin successful!");
        System.out.println("Welcome, " + currentStudent.getName());
        System.out.println("Student ID: " + currentStudent.getStudentId());

    } else {
        System.out.println("\nInvalid email or password.");
    }
}

public static void logoutStudent() {

    if (currentStudent == null) {
        System.out.println("\nNo student is currently logged in.");
        return;
    }

    System.out.println("\nGoodbye, " + currentStudent.getName());

    currentStudent = null;

    System.out.println("Logout successful!");
}
public static void addBook() {

    if (currentStudent == null) {
        System.out.println("\nPlease login first to add a book.");
        return;
    }

    System.out.println("\n========== ADD A NEW BOOK ==========");

    System.out.print("Enter book title: ");
    String title = sc.nextLine();

    System.out.print("Enter author name: ");
    String author = sc.nextLine();

    System.out.print("Enter subject: ");
    String subject = sc.nextLine();

    System.out.print("Enter semester (1-8): ");
    int semester;

    try {
        semester = Integer.parseInt(sc.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Invalid semester. Please enter a number.");
        return;
    }

    String result = bookService.addBook(
        title,
        author,
        subject,
        semester,
        currentStudent.getStudentId()
    );

    System.out.println("\n" + result);
}

public static void searchBooks() {

    System.out.println("\n========== SEARCH BOOKS ==========");
    System.out.println("1. Search by Title");
    System.out.println("2. Search by Author");
    System.out.println("3. Search by Subject");
    System.out.println("4. Search by Semester");

    System.out.print("Enter your choice: ");
    String choice = sc.nextLine();

    switch (choice) {

        case "1":
            System.out.print("Enter book title: ");
            bookService.searchByTitle(sc.nextLine());
            break;

        case "2":
            System.out.print("Enter author name: ");
            bookService.searchByAuthor(sc.nextLine());
            break;

        case "3":
            System.out.print("Enter subject: ");
            bookService.searchBySubject(sc.nextLine());
            break;

        case "4":
            System.out.print("Enter semester: ");

            try {
                int semester = Integer.parseInt(sc.nextLine());
                bookService.searchBySemester(semester);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
            break;

        default:
            System.out.println("Invalid search choice.");
    }
}

public static void sendExchangeRequest() {

    // Check login
    if (currentStudent == null) {
        System.out.println("\nPlease login first to send an exchange request.");
        return;
    }

    System.out.println("\n========== SEND EXCHANGE REQUEST ==========");

    // Display available books
    bookService.viewAllBooks();

    System.out.print("\nEnter the Book ID you want to request: ");

    int bookId;

    try {
        bookId = Integer.parseInt(sc.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Please enter a valid Book ID.");
        return;
    }

    // Send request
    String result = exchangeRequestService.sendRequest(
            bookId,
            currentStudent.getStudentId()
    );

    System.out.println("\n" + result);
}
public static void acceptExchangeRequest() {

    if (currentStudent == null) {
        System.out.println("Please login first.");
        return;
    }

    exchangeRequestService.viewRequests(
            currentStudent.getStudentId()
    );

    System.out.print("Enter Request ID to accept: ");

    try {
        int requestId = Integer.parseInt(sc.nextLine());

        String result = exchangeRequestService.acceptRequest(
                requestId,
                currentStudent.getStudentId()
        );

        System.out.println(result);

    } catch (NumberFormatException e) {
        System.out.println("Invalid Request ID.");
    }
}

public static void rejectExchangeRequest() {

    if (currentStudent == null) {
        System.out.println("Please login first.");
        return;
    }

    exchangeRequestService.viewRequests(
            currentStudent.getStudentId()
    );

    System.out.print("Enter Request ID to reject: ");

    try {
        int requestId = Integer.parseInt(sc.nextLine());

        String result = exchangeRequestService.rejectRequest(
                requestId,
                currentStudent.getStudentId()
        );

        System.out.println(result);

    } catch (NumberFormatException e) {
        System.out.println("Invalid Request ID.");
    }
}

public static void editBookDetails() {

    if (currentStudent == null) {
        System.out.println("Please login first.");
        return;
    }

    bookService.viewAllBooks();

    System.out.print("Enter Book ID to edit: ");
    int bookId = Integer.parseInt(sc.nextLine());

    System.out.print("Enter new title: ");
    String title = sc.nextLine();

    System.out.print("Enter new author: ");
    String author = sc.nextLine();

    System.out.print("Enter new subject: ");
    String subject = sc.nextLine();

    System.out.print("Enter new semester: ");
    int semester = Integer.parseInt(sc.nextLine());

    String result = bookService.editBook(
        bookId, title, author, subject,
        semester, currentStudent.getStudentId()
    );

    System.out.println(result);
}

public static void deleteBookDetails() {

    if (currentStudent == null) {
        System.out.println("Please login first.");
        return;
    }

    bookService.viewAllBooks();

    System.out.print("Enter Book ID to delete: ");

    try {
        int bookId = Integer.parseInt(sc.nextLine());

        String result = bookService.deleteBook(
            bookId,
            currentStudent.getStudentId()
        );

        System.out.println(result);

    } catch (NumberFormatException e) {
        System.out.println("Invalid Book ID.");
    }
}

public static void showMyProfile() {

    if (currentStudent == null) {
        System.out.println("Please login first.");
        return;
    }

    System.out.println("\n========== MY PROFILE ==========");
    System.out.println("Student ID: " + currentStudent.getStudentId());
    System.out.println("Name: " + currentStudent.getName());
    System.out.println("Email: " + currentStudent.getEmail());
    

    System.out.println("\n========== MY BOOKS ==========");

    for (model.Book book : bookService.getMyBooks(
            currentStudent.getStudentId())) {
        System.out.println("Book ID: " + book.getBookId());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Status: " + book.getStatus());
    }
}





}
