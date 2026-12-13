package com.example.hospital.service;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Department;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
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

    private void autoCompletePastAppointments(List<Appointment> appointments) {
        LocalDate today = LocalDate.now();
        for (Appointment app : appointments) {
            if (app.getStatus() == Appointment.AppointmentStatus.ACTIVE
                    && app.getAdmissionDate() != null
                    && app.getAdmissionDate().isBefore(today)) {
                app.setStatus(Appointment.AppointmentStatus.COMPLETED);
                appointmentRepository.save(app);
            }
        }
    }

    public Appointment getAppointmentById(String id) {
        Appointment app = appointmentRepository.findById(id);
        if (app != null
                && app.getStatus() == Appointment.AppointmentStatus.ACTIVE
                && app.getAdmissionDate() != null
                && app.getAdmissionDate().isBefore(LocalDate.now())) {
            app.setStatus(Appointment.AppointmentStatus.COMPLETED);
            appointmentRepository.save(app);
        }
        return app;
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

        if (appointment.getStatus() == Appointment.AppointmentStatus.COMPLETED
                && appointment.getAdmissionDate() != null
                && appointment.getAdmissionDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Eroare: O programare COMPLETED nu poate avea o data din viitor!");
        }

        appointmentRepository.save(appointment);
    }

    public void deleteAppointment(String id) {
        appointmentRepository.delete(id);
    }

    public List<Appointment> getAllAppointments() {
        List<Appointment> all = appointmentRepository.findAll();
        autoCompletePastAppointments(all);
        return all;
    }

    private Comparator<Appointment> buildComparator(String field, String dir) {
        Comparator<Appointment> comp = switch (field != null ? field : "admissionDate") {
            case "status" -> Comparator.comparing(a -> a.getStatus() != null ? a.getStatus().name() : "", String.CASE_INSENSITIVE_ORDER);
            case "departmentId" -> Comparator.comparing(Appointment::getDepartmentId, SortUtils.naturalIdComparator());
            case "patientId" -> Comparator.comparing(Appointment::getPatientId, SortUtils.naturalIdComparator());
            case "id" -> Comparator.comparing(Appointment::getId, SortUtils.naturalIdComparator());
            default -> Comparator.comparing(Appointment::getAdmissionDate, Comparator.nullsLast(Comparator.naturalOrder()));
        };
        if ("desc".equalsIgnoreCase(dir)) {
            comp = comp.reversed();
        }
        return comp;
    }

    public List<Appointment> searchAppointments(String status, String departmentId, String patientId,
                                                LocalDate dateFrom, LocalDate dateTo,
                                                String sortField, String sortDir, String sortField2, String sortDir2) {
        List<Appointment> all = getAllAppointments();

        Comparator<Appointment> comparator = buildComparator(sortField, sortDir);
        if (sortField2 != null && !sortField2.isBlank() && !sortField2.equalsIgnoreCase(sortField)) {
            comparator = comparator.thenComparing(buildComparator(sortField2, sortDir2));
        }

        return all.stream()
                .filter(a -> status == null || status.isBlank() || (a.getStatus() != null && a.getStatus().name().equalsIgnoreCase(status.trim())))
                .filter(a -> departmentId == null || departmentId.isBlank() || departmentId.trim().equals(a.getDepartmentId()))
                .filter(a -> patientId == null || patientId.isBlank() || patientId.trim().equals(a.getPatientId()))
                .filter(a -> dateFrom == null || (a.getAdmissionDate() != null && !a.getAdmissionDate().isBefore(dateFrom)))
                .filter(a -> dateTo == null || (a.getAdmissionDate() != null && !a.getAdmissionDate().isAfter(dateTo)))
                .sorted(comparator)
                .toList();
    }

    public List<Appointment> getAppointmentByPatientID(String id) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : getAllAppointments()) {
            if (id != null && id.equals(a.getPatientId())) {
                result.add(a);
            }
        }
        return result;
    }
}