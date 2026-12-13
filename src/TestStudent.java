
import model.Student;

public class TestStudent {

    public static void main(String[] args) {

        // Creating the first student object
        Student s1 = new Student(
            101,
            "Rahul",
            "rahul@gmail.com",
            "rahul123"
        );

        // Displaying student details
        System.out.println("----- STUDENT DETAILS -----");

        System.out.println("Student ID: " + s1.getStudentId());
        System.out.println("Name: " + s1.getName());
        System.out.println("Email: " + s1.getEmail());

        // Updating student name
        s1.setName("Aman");

        System.out.println("\n----- UPDATED DETAILS -----");

        System.out.println("Student ID: " + s1.getStudentId());
        System.out.println("Name: " + s1.getName());
        System.out.println("Email: " + s1.getEmail());
    }
}
