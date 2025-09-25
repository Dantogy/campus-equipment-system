package edu.cit.ygot.dante.campusequipmentloan.controller;


import edu.cit.ygot.dante.campusequipmentloan.DTO.StudentDTO;
import edu.cit.ygot.dante.campusequipmentloan.DTO.StudentLoginDTO;
import edu.cit.ygot.dante.campusequipmentloan.DTO.StudentRegisterDTO;
import edu.cit.ygot.dante.campusequipmentloan.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Register new student
    @PostMapping("/register")
    public ResponseEntity<StudentDTO> register(@Valid @RequestBody StudentRegisterDTO dto) {
        StudentDTO savedStudent = studentService.registerStudent(dto);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // Login student
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody StudentLoginDTO dto) {
        try {
            StudentDTO student = studentService.login(dto);
            return ResponseEntity.ok(student);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        StudentDTO student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }
}
