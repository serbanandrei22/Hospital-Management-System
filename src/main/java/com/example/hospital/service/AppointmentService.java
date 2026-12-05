package com.example.hospital.service;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Department;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final DepartmentService departmentService;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientService patientService,
                              DepartmentService departmentService) {
        this.appointmentRepository = appointmentRepository;
        this.patientService = patientService;
        this.departmentService = departmentService;
    }

    public Appointment getAppointmentById(String id) {
        return appointmentRepository.findById(id);
    }

    public void saveAppointment(Appointment appointment) {
        Patient p = patientService.getPatientById(appointment.getPatientId());
        if (p == null) {
            throw new IllegalArgumentException("Eroare: Pacientul cu ID-ul " + appointment.getPatientId() + " nu exista!");
        }

        Department d = departmentService.getDepartmentById(appointment.getDepartmentId());
        if (d == null) {
            throw new IllegalArgumentException("Eroare: Departamentul cu ID-ul " + appointment.getDepartmentId() + " nu exista!");
        }

        if (appointment.getStatus() == Appointment.AppointmentStatus.ACTIVE
                && appointment.getAdmissionDate() != null
                && appointment.getAdmissionDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Eroare: O programare ACTIVE nu poate avea o data din trecut!");
        }

        appointmentRepository.save(appointment);
    }

    public void deleteAppointment(String id) {
        appointmentRepository.delete(id);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> getAppointmentByPatientID(String id) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : appointmentRepository.findAll()) {
            if (id != null && id.equals(a.getPatientId())) {
                result.add(a);
            }
        }
        return result;
    }
}