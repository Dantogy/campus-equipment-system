package edu.cit.ygot.dante.campusequipmentloan.DTO;

public class StudentDTO {
    private String studentNo;
    private String name;
    private String email;

    public StudentDTO() {}

    public StudentDTO(String studentNo, String name, String email) {
        this.studentNo = studentNo;
        this.name = name;
        this.email = email;
    }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}