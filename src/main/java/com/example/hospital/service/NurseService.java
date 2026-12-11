package com.example.hospital.service;

import com.example.hospital.model.Department;
import com.example.hospital.model.Nurse;
import com.example.hospital.repository.NurseRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class NurseService {
    private final NurseRepository nurseRepository;
    private final DepartmentService departmentService;

    public NurseService(NurseRepository nurseRepository, DepartmentService departmentService) {
        this.nurseRepository = nurseRepository;
        this.departmentService = departmentService;
    }

    public void saveNurse(Nurse nurse) {
        Department d = departmentService.getDepartmentById(nurse.getDepartmentId());
        if (d == null) {
            throw new IllegalArgumentException("Eroare: Departamentul cu ID-ul " + nurse.getDepartmentId() + " nu exista!");
        }
        nurseRepository.save(nurse);
    }

    public Nurse getNurseById(String id) {
        return nurseRepository.findById(id);
    }

    public List<Nurse> getAllNurses() {
        return nurseRepository.findAll();
    }

    public List<Nurse> searchNurses(String name, String qualificationLevel, String departmentId, String sortField, String sortDir) {
        Comparator<Nurse> comparator = switch (sortField != null ? sortField : "name") {
            case "qualificationLevel" -> Comparator.comparing(n -> n.getQualificationLevel() != null ? n.getQualificationLevel().name() : "", String.CASE_INSENSITIVE_ORDER);
            case "departmentId" -> Comparator.comparing(Nurse::getDepartmentId, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "id" -> Comparator.comparing(Nurse::getId, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            default -> Comparator.comparing(Nurse::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
        };
        if ("desc".equalsIgnoreCase(sortDir)) {
            comparator = comparator.reversed();
        }

        return nurseRepository.findAll().stream()
                .filter(n -> name == null || name.isBlank() || (n.getName() != null && n.getName().toLowerCase().contains(name.trim().toLowerCase())))
                .filter(n -> qualificationLevel == null || qualificationLevel.isBlank() || (n.getQualificationLevel() != null && n.getQualificationLevel().name().equalsIgnoreCase(qualificationLevel.trim())))
                .filter(n -> departmentId == null || departmentId.isBlank() || departmentId.trim().equals(n.getDepartmentId()))
                .sorted(comparator)
                .toList();
    }

    public void deleteNurse(String id) {
        nurseRepository.delete(id);
    }
}