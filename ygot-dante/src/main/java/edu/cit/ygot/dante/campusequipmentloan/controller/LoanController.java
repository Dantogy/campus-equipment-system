package edu.cit.ygot.dante.campusequipmentloan.controller;

import edu.cit.ygot.dante.campusequipmentloan.entity.Equipment;
import edu.cit.ygot.dante.campusequipmentloan.entity.Loan;
import edu.cit.ygot.dante.campusequipmentloan.service.LoanService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // DTO for creating loan request
    public static class CreateLoanRequest {
        @NotNull
        private Long equipmentId;
        @NotNull
        private Long studentId;

        public Long getEquipmentId() {
            return equipmentId;
        }

        public void setEquipmentId(Long equipmentId) {
            this.equipmentId = equipmentId;
        }

        public Long getStudentId() {
            return studentId;
        }

        public void setStudentId(Long studentId) {
            this.studentId = studentId;
        }
    }

    @PostMapping("/loans")
    public ResponseEntity<?> createLoan(@Valid @RequestBody CreateLoanRequest request) {
        try {
            Loan loan = loanService.createLoan(request.getEquipmentId(), request.getStudentId());
            return new ResponseEntity<>(loan, HttpStatus.CREATED);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/loans/{id}/return")
    public ResponseEntity<?> returnLoan(@PathVariable Long id) {
        try {
            Loan loan = loanService.returnLoan(id);
            return ResponseEntity.ok(loan);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}