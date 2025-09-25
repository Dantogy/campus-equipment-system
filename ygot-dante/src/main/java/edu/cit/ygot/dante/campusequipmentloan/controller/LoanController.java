package edu.cit.ygot.dante.campusequipmentloan.controller;

import edu.cit.ygot.dante.campusequipmentloan.entity.Loan;
import edu.cit.ygot.dante.campusequipmentloan.entity.Student;
import edu.cit.ygot.dante.campusequipmentloan.entity.Equipment;
import edu.cit.ygot.dante.campusequipmentloan.service.LoanService;
import edu.cit.ygot.dante.campusequipmentloan.service.StudentService;
import edu.cit.ygot.dante.campusequipmentloan.service.EquipmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class LoanController {

    private final LoanService loanService;
    private final StudentService studentService;
    private final EquipmentService equipmentService;

    public LoanController(LoanService loanService,
                          StudentService studentService,
                          EquipmentService equipmentService) {
        this.loanService = loanService;
        this.studentService = studentService;
        this.equipmentService = equipmentService;
    }

    public static class CreateLoanRequest {
        @NotNull
        private Long equipmentId;
        @NotNull
        private Long studentId;
        @NotNull
        private LocalDate startDate;

        public Long getEquipmentId() { return equipmentId; }
        public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

        public Long getStudentId() { return studentId; }
        public void setStudentId(Long studentId) { this.studentId = studentId; }

        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    }

    public static class ReturnLoanRequest {
        @NotNull
        private LocalDate returnDate;

        public LocalDate getReturnDate() { return returnDate; }
        public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    }

    @PostMapping("/loans")
    public ResponseEntity<?> createLoan(@Valid @RequestBody CreateLoanRequest request) {
        Equipment equipment = null;
        Student student = null;

        try {
            equipment = equipmentService.getEquipmentById(request.getEquipmentId());
        } catch (Exception ignored) {}

        try {
            student = studentService.getStudentEntityById(request.getStudentId());
        } catch (Exception ignored) {}

        if (equipment == null && student == null) {
            return ResponseEntity.ok("equipmentId and studentId not found");
        }
        if (equipment == null) {
            return ResponseEntity.ok("equipmentId not found");
        }
        if (student == null) {
            return ResponseEntity.ok("studentId not found");
        }

        try {
            Loan loan = loanService.createLoan(
                    request.getEquipmentId(),
                    request.getStudentId(),
                    request.getStartDate()
            );
            return new ResponseEntity<>(loan, HttpStatus.CREATED);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/loans/{id}/return")
    public ResponseEntity<?> returnLoan(@PathVariable Long id, @Valid @RequestBody ReturnLoanRequest request) {
        try {
            Loan loan = loanService.returnLoan(id, request.getReturnDate());
            return ResponseEntity.ok(loan);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.ok("loan not found");
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
