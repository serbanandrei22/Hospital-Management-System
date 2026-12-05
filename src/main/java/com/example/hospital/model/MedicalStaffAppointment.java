package com.example.hospital.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "medical_staff_appointments")
public class MedicalStaffAppointment implements HasId {
    @Id
    @Column(length = 50)
    private String id;

    @NotBlank(message = "Programarea este obligatorie")
    @Column(name = "appointment_id")
    private String appointmentId;

    @NotBlank(message = "Personalul medical este obligatoriu")
    @Column(name = "medical_staff_id")
    private String medicalStaffId;

    public MedicalStaffAppointment() {}

    public MedicalStaffAppointment(String id, String appointmentId, String medicalStaffId) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.medicalStaffId = medicalStaffId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getMedicalStaffId() {
        return medicalStaffId;
    }

    public void setMedicalStaffId(String medicalStaffId) {
        this.medicalStaffId = medicalStaffId;
    }
}