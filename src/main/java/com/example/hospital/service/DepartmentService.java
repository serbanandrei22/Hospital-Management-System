package com.example.hospital.service;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Department;
import com.example.hospital.model.Doctor;
import com.example.hospital.model.Hospital;
import com.example.hospital.model.Nurse;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.DepartmentRepository;
import com.example.hospital.repository.DoctorRepository;
import com.example.hospital.repository.NurseRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final HospitalService hospitalService;
    private final DoctorRepository doctorRepository;
    private final NurseRepository nurseRepository;
    private final AppointmentRepository appointmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository,
                             HospitalService hospitalService,
                             DoctorRepository doctorRepository,
                             NurseRepository nurseRepository,
                             AppointmentRepository appointmentRepository) {
        this.departmentRepository = departmentRepository;
        this.hospitalService = hospitalService;
        this.doctorRepository = doctorRepository;
        this.nurseRepository = nurseRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public void saveDepartment(Department department) {
        Hospital h = hospitalService.getHospitalById(department.getHospitalId());
        if (h == null) {
            throw new IllegalArgumentException("Eroare: Spitalul cu ID-ul " + department.getHospitalId() + " nu exista!");
        }
        for (Department existing : departmentRepository.findAll()) {
            boolean sameId = department.getId() != null && department.getId().equals(existing.getId());
            if (!sameId &&
                    existing.getName().equalsIgnoreCase(department.getName().trim()) &&
                    existing.getHospitalId().equals(department.getHospitalId().trim())) {
                throw new IllegalArgumentException("Eroare: Acest departament exista deja in spitalul selectat");
            }
        }
        departmentRepository.save(department);
    }

    public Department getDepartmentById(String id) {
        return departmentRepository.findById(id);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public List<Department> searchDepartments(String name, String hospitalId, String sortField, String sortDir) {
        Comparator<Department> comparator = switch (sortField != null ? sortField : "name") {
            case "hospitalId" -> Comparator.comparing(Department::getHospitalId, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "id" -> Comparator.comparing(Department::getId, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            default -> Comparator.comparing(Department::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
        };
        if ("desc".equalsIgnoreCase(sortDir)) {
            comparator = comparator.reversed();
        }

        return departmentRepository.findAll().stream()
                .filter(d -> name == null || name.isBlank() || (d.getName() != null && d.getName().toLowerCase().contains(name.trim().toLowerCase())))
                .filter(d -> hospitalId == null || hospitalId.isBlank() || hospitalId.trim().equals(d.getHospitalId()))
                .sorted(comparator)
                .toList();
    }

    public void deleteDepartment(String id) {
        for (Doctor doc : doctorRepository.findAll()) {
            if (id.equals(doc.getDepartmentId())) {
                throw new IllegalArgumentException("Eroare: Nu poti sterge departamentul deoarece are doctori asociati!");
            }
        }
        for (Nurse nurse : nurseRepository.findAll()) {
            if (id.equals(nurse.getDepartmentId())) {
                throw new IllegalArgumentException("Eroare: Nu poti sterge departamentul deoarece are asistente asociate!");
            }
        }
        for (Appointment app : appointmentRepository.findAll()) {
            if (id.equals(app.getDepartmentId())) {
                throw new IllegalArgumentException("Eroare: Nu poti sterge departamentul deoarece are programari asociate!");
            }
        }
        departmentRepository.delete(id);
    }
}