
package model;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private String password;

    // Constructor
    public Student(int studentId, String name,
                   String email, String password) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Getters

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
    public String getPassword() {
    return password;
}

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    // Check whether entered password matches
     public boolean checkPassword(String enteredPassword) {
    return password.equals(enteredPassword);
    }
}
