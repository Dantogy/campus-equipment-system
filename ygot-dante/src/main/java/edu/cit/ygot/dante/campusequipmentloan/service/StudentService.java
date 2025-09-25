package edu.cit.ygot.dante.campusequipmentloan.service;

import edu.cit.ygot.dante.campusequipmentloan.entity.Student;
import edu.cit.ygot.dante.campusequipmentloan.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }
    public Student save(Student student) {
        return studentRepository.save(student);
    }

}