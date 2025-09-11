package edu.cit.ygot.dante.campusequipmentloan.service;

import edu.cit.ygot.dante.campusequipmentloan.entity.Equipment;
import edu.cit.ygot.dante.campusequipmentloan.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentService(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    public List<Equipment> getAvailableEquipment() {
        return equipmentRepository.findByAvailableTrue();
    }

    public Equipment getEquipmentById(Long id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found"));
    }
    public Equipment save(Equipment equipment) {
        return equipmentRepository.save(equipment);
    }
}
