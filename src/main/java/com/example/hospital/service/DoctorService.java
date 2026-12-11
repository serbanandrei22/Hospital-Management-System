package com.example.hospital.service;

import com.example.hospital.model.Department;
import com.example.hospital.model.Doctor;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final DepartmentService departmentService;

    public DoctorService(DoctorRepository doctorRepository, DepartmentService departmentService) {
        this.doctorRepository = doctorRepository;
        this.departmentService = departmentService;
    }

    public void saveDoctor(Doctor doctor) {
        Department d = departmentService.getDepartmentById(doctor.getDepartmentId());
        if (d == null) {
            throw new IllegalArgumentException("Eroare: Departamentul cu ID-ul " + doctor.getDepartmentId() + " nu exista!");
        }
        for (Doctor existing : doctorRepository.findAll()) {
            boolean sameId = doctor.getId() != null && doctor.getId().equals(existing.getId());
            if (!sameId && existing.getLicenseNumber().equalsIgnoreCase(doctor.getLicenseNumber().trim())) {
                throw new IllegalArgumentException("Eroare: Exista deja un doctor cu numarul de licenta " + doctor.getLicenseNumber() + "!");
            }
        }
        doctorRepository.save(doctor);
    }

    public Doctor getDoctorById(String id) {
        return doctorRepository.findById(id);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public List<Doctor> searchDoctors(String name, String licenseNumber, String departmentId, String sortField, String sortDir) {
        Comparator<Doctor> comparator = switch (sortField != null ? sortField : "name") {
            case "licenseNumber" -> Comparator.comparing(Doctor::getLicenseNumber, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "departmentId" -> Comparator.comparing(Doctor::getDepartmentId, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "id" -> Comparator.comparing(Doctor::getId, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            default -> Comparator.comparing(Doctor::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
        };
        if ("desc".equalsIgnoreCase(sortDir)) {
            comparator = comparator.reversed();
        }

        return doctorRepository.findAll().stream()
                .filter(d -> name == null || name.isBlank() || (d.getName() != null && d.getName().toLowerCase().contains(name.trim().toLowerCase())))
                .filter(d -> licenseNumber == null || licenseNumber.isBlank() || (d.getLicenseNumber() != null && d.getLicenseNumber().toLowerCase().contains(licenseNumber.trim().toLowerCase())))
                .filter(d -> departmentId == null || departmentId.isBlank() || departmentId.trim().equals(d.getDepartmentId()))
                .sorted(comparator)
                .toList();
    }

    public void deleteDoctor(String id) {
        doctorRepository.delete(id);
    }
}