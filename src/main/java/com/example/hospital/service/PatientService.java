package com.example.hospital.service;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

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