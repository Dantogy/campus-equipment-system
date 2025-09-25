package edu.cit.ygot.dante.campusequipmentloan.DTO;

public class StudentRegisterDTO {
    private String studentNo;
    private String name;
    private String email;
    private String password;

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
