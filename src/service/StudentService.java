
package service;

import model.Student;
import repository.StudentRepository;

public class StudentService {

    private StudentRepository studentRepository;

    public StudentService() {
        studentRepository = new StudentRepository();
    }

    // Register a new student
    public String registerStudent(String name, String email,
                                  String password) {

        if (name == null || name.trim().isEmpty()) {
            return "Name cannot be empty.";
        }

        if (email == null || !email.contains("@")
                || !email.contains(".")) {
            return "Please enter a valid email.";
        }

        if (password == null || password.length() < 6) {
            return "Password must contain at least 6 characters.";
        }

        if (studentRepository.emailExists(email.trim())) {
            return "This email is already registered.";
        }

        Student student = new Student(
                0,
                name.trim(),
                email.trim(),
                password
        );

        int studentId = studentRepository.addStudent(student);

        if (studentId == -1) {
            return "Registration failed. Please try again.";
        }

        return "Registration successful! Your Student ID is: "
                + studentId;
    }

    // Login an existing student
    public Student loginStudent(String email, String password) {

        if (email == null || password == null) {
            return null;
        }

        Student student = studentRepository.findByEmail(email.trim());

        if (student == null) {
            return null;
        }

        if (student.checkPassword(password)) {
            return student;
        }

        return null;
    }
}
