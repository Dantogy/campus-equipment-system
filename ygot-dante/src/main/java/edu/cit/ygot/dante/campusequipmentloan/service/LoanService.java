package edu.cit.ygot.dante.campusequipmentloan.service;

import edu.cit.ygot.dante.campusequipmentloan.entity.Equipment;
import edu.cit.ygot.dante.campusequipmentloan.entity.Loan;
import edu.cit.ygot.dante.campusequipmentloan.entity.Student;
import edu.cit.ygot.dante.campusequipmentloan.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final EquipmentService equipmentService;
    private final StudentService studentService;

    private static final int MAX_ACTIVE_LOANS = 2;
    private static final int LOAN_LENGTH_DAYS = 7;

    public LoanService(LoanRepository loanRepository,
                       EquipmentService equipmentService,
                       StudentService studentService) {
        this.loanRepository = loanRepository;
        this.equipmentService = equipmentService;
        this.studentService = studentService;
    }

    public List<Equipment> getAvailableEquipment() {
        return equipmentService.getAvailableEquipment();
    }

    @Transactional
    public Loan createLoan(Long equipmentId, Long studentId, LocalDate startDate) {
        Equipment equipment = null;
        try {
            equipment = equipmentService.getEquipmentById(equipmentId);
        } catch (Exception e) {
            // ignore, handled later
        }

        Student student = null;
        try {
            student = studentService.getStudentEntityById(studentId);

        } catch (Exception e) {
            // ignore, handled later
        }

        // If either is missing, just return null (controller decides response)
        if (equipment == null || student == null) {
            return null;
        }

        if (!equipment.isAvailable()) {
            throw new IllegalStateException("Equipment is not available");
        }

        List<Loan> activeLoans = loanRepository.findByStudentAndStatus(student, Loan.LoanStatus.ACTIVE);
        if (activeLoans.size() >= MAX_ACTIVE_LOANS) {
            throw new IllegalStateException("Student has reached max active loans");
        }

        Loan loan = new Loan();
        loan.setEquipment(equipment);
        loan.setStudent(student);
        loan.setStartDate(startDate);
        loan.setDueDate(startDate.plusDays(LOAN_LENGTH_DAYS));
        loan.setStatus(Loan.LoanStatus.ACTIVE);

        equipment.setAvailable(false);
        equipmentService.save(equipment);

        return loanRepository.save(loan);
    }


    @Transactional
    public Loan returnLoan(Long loanId, LocalDate returnDate) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));

        if (loan.getStatus() != Loan.LoanStatus.ACTIVE && loan.getStatus() != Loan.LoanStatus.OVERDUE) {
            throw new IllegalStateException("Loan is not active or overdue");
        }

        loan.setReturnDate(returnDate);

        if (returnDate.isAfter(loan.getDueDate())) {
            long daysLate = java.time.temporal.ChronoUnit.DAYS.between(loan.getDueDate(), returnDate);
            double penaltyAmount = daysLate * 50.0;
            loan.setPenalty(penaltyAmount);
            loan.setStatus(Loan.LoanStatus.OVERDUE);
        } else {
            loan.setPenalty(0.0);
            loan.setStatus(Loan.LoanStatus.RETURNED);
        }

        Equipment equipment = loan.getEquipment();
        equipment.setAvailable(true);
        equipmentService.save(equipment);

        return loanRepository.save(loan);
    }

}
