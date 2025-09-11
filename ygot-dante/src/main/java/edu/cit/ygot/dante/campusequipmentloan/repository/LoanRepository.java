package edu.cit.ygot.dante.campusequipmentloan.repository;


import edu.cit.ygot.dante.campusequipmentloan.entity.Loan;
import edu.cit.ygot.dante.campusequipmentloan.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByStudentAndStatus(edu.cit.ygot.dante.campusequipmentloan.entity.Loan.LoanStatus status, Student student);
    List<Loan> findByStudentAndStatusIn(Student student, List<Loan.LoanStatus> statuses);
}