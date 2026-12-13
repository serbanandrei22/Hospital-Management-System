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

    private Comparator<Doctor> buildComparator(String field, String dir) {
        Comparator<Doctor> comp = switch (field != null ? field : "name") {
            case "licenseNumber" -> Comparator.comparing(Doctor::getLicenseNumber, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "departmentId" -> Comparator.comparing(Doctor::getDepartmentId, SortUtils.naturalIdComparator());
            case "id" -> Comparator.comparing(Doctor::getId, SortUtils.naturalIdComparator());
            default -> Comparator.comparing(Doctor::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
        };
        if ("desc".equalsIgnoreCase(dir)) {
            comp = comp.reversed();
        }
        return comp;
    }

    public List<Doctor> searchDoctors(String name, String licenseNumber, String departmentId,
                                      String sortField, String sortDir, String sortField2, String sortDir2) {
        Comparator<Doctor> comparator = buildComparator(sortField, sortDir);
        if (sortField2 != null && !sortField2.isBlank()) {
            comparator = comparator.thenComparing(buildComparator(sortField2, sortDir2));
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