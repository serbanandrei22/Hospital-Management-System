package com.example.hospital.service;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    public PatientService(PatientRepository patientRepository, AppointmentRepository appointmentRepository) {
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public void savePatient(Patient patient) {
        for (Patient existing : patientRepository.findAll()) {
            boolean sameId = patient.getId() != null && patient.getId().equals(existing.getId());
            if (!sameId && existing.getEmail().equalsIgnoreCase(patient.getEmail().trim())) {
                throw new IllegalArgumentException("Eroare: Exista deja un pacient inregistrat cu email-ul " + patient.getEmail() + "!");
            }
        }
        patientRepository.save(patient);
    }

    public Patient getPatientById(String id) {
        return patientRepository.findById(id);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    private Comparator<Patient> buildComparator(String field, String dir) {
        Comparator<Patient> comp = switch (field != null ? field : "name") {
            case "email" -> Comparator.comparing(Patient::getEmail, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "phoneNumber" -> Comparator.comparing(Patient::getPhoneNumber, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "id" -> Comparator.comparing(Patient::getId, SortUtils.naturalIdComparator());
            default -> Comparator.comparing(Patient::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
        };
        if ("desc".equalsIgnoreCase(dir)) {
            comp = comp.reversed();
        }
        return comp;
    }

    public List<Patient> searchPatients(String name, String email, String phoneNumber,
                                        String sortField, String sortDir, String sortField2, String sortDir2) {
        Comparator<Patient> comparator = buildComparator(sortField, sortDir);
        if (sortField2 != null && !sortField2.isBlank()) {
            comparator = comparator.thenComparing(buildComparator(sortField2, sortDir2));
        }

        return patientRepository.findAll().stream()
                .filter(p -> name == null || name.isBlank() || (p.getName() != null && p.getName().toLowerCase().contains(name.trim().toLowerCase())))
                .filter(p -> email == null || email.isBlank() || (p.getEmail() != null && p.getEmail().toLowerCase().contains(email.trim().toLowerCase())))
                .filter(p -> phoneNumber == null || phoneNumber.isBlank() || (p.getPhoneNumber() != null && p.getPhoneNumber().toLowerCase().contains(phoneNumber.trim().toLowerCase())))
                .sorted(comparator)
                .toList();
    }

    public void deletePatient(String id) {
        List<Appointment> allAppointments = appointmentRepository.findAll();

        for (Appointment app : allAppointments) {
            if (id.equals(app.getPatientId())) {
                String status = app.getStatus() != null ? app.getStatus().toString() : "";
                if (!"COMPLETED".equalsIgnoreCase(status)) {
                    throw new IllegalArgumentException(
                            "Eroare: Nu poti sterge pacientul deoarece are programari care nu sunt COMPLETED!"
                    );
                }
            }
        }

        for (Appointment app : allAppointments) {
            if (id.equals(app.getPatientId())) {
                appointmentRepository.delete(app.getId());
            }
        }

        patientRepository.delete(id);
    }
}