package edu.cit.ygot.dante.campusequipmentloan.repository;


import edu.cit.ygot.dante.campusequipmentloan.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    List<Equipment> findByAvailableTrue();
}
