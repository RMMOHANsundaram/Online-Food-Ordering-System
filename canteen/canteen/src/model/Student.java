package model;

public class Student {

    private String name;
    private String rollNo;
    private String email;
    private String phone;
    private String password;

    public Student(String name, String rollNo, String email, String phone, String password) {
        this.name = name;
        this.rollNo = rollNo;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }
}