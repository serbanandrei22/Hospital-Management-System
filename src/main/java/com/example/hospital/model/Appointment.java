package com.example.hospital.model;

import jakarta.persistence.*;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="appointments")
public class Appointment implements HasId {
    public enum AppointmentStatus {
        ACTIVE,
        COMPLETED
    }

    @Id
    @Column(length=50)
    private String id;

    @Column(name="departmentId")
    private String departmentId;

    @Column(name="patientId")
    private String patientId;

    @Column(name="admissionDate")
    private LocalDate admissionDate;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name="appointmentmedicallstaff",joinColumns = @JoinColumn(name="appointmentId"))
    @Column(name="staff_id")
    private List<String> medicalStaff;

    public Appointment() {
        this.medicalStaff = new ArrayList<>();
    }

    public Appointment(String id, String departmentId, String patientId, LocalDate admissionDate, AppointmentStatus status) {
        this.id = id;
        this.departmentId = departmentId;
        this.patientId = patientId;
        this.admissionDate = admissionDate;
        this.status = status;
        this.medicalStaff = new ArrayList<>();
    }

    public String getId() {
        return id;}
    public void setId(String id) {
        this.id = id;}
    public String getDepartmentId() {
        return departmentId;}
    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;}
    public String getPatientId() {
        return patientId;}
    public void setPatientId(String patientId) {
        this.patientId = patientId;}
    public LocalDate getAdmissionDate() {
        return admissionDate;}
    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;}
    public AppointmentStatus getStatus() {
        return status;}
    public void setStatus(AppointmentStatus status) {
        this.status = status;}
    public List<String> getMedicalStaff() {
        return medicalStaff;}
    public void setMedicalStaff(List<String> medicalStaff) {
        this.medicalStaff = medicalStaff;}
}