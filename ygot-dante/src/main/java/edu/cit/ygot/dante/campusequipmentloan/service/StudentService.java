package edu.cit.ygot.dante.campusequipmentloan.service;

import edu.cit.ygot.dante.campusequipmentloan.DTO.StudentDTO;
import edu.cit.ygot.dante.campusequipmentloan.DTO.StudentLoginDTO;
import edu.cit.ygot.dante.campusequipmentloan.DTO.StudentRegisterDTO;
import edu.cit.ygot.dante.campusequipmentloan.entity.Student;
import edu.cit.ygot.dante.campusequipmentloan.repository.StudentRepository;
import org.springframework.stereotype.Service;



@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentDTO registerStudent(StudentRegisterDTO dto) {
        Student student = new Student();
        student.setStudentNo(dto.getStudentNo());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setPassword(dto.getPassword()); // REMINDER: hash later
        Student saved = studentRepository.save(student);

        return new StudentDTO(saved.getStudentNo(), saved.getName(), saved.getEmail());
    }

    public StudentDTO login(StudentLoginDTO dto) {
        Student student = studentRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!student.getPassword().equals(dto.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return new StudentDTO(student.getStudentNo(), student.getName(), student.getEmail());
    }

    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        return new StudentDTO(student.getStudentNo(), student.getName(), student.getEmail());
    }

    // ✅ New method to return the entity for internal service use
    public Student getStudentEntityById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }
}


