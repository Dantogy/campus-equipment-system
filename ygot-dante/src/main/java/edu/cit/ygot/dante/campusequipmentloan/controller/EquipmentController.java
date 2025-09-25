package edu.cit.ygot.dante.campusequipmentloan.controller;

import edu.cit.ygot.dante.campusequipmentloan.entity.Equipment;
import edu.cit.ygot.dante.campusequipmentloan.service.EquipmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @PostMapping
    public ResponseEntity<Equipment> addEquipment(@Valid @RequestBody Equipment equipment) {
        // By default, new equipment is available = true (as per entity default)
        Equipment savedEquipment = equipmentService.save(equipment);
        return new ResponseEntity<>(savedEquipment, HttpStatus.CREATED);
    }

    @GetMapping("/available")
    public ResponseEntity<?> getAvailableEquipment() {
        return ResponseEntity.ok(equipmentService.getAvailableEquipment());
    }
}