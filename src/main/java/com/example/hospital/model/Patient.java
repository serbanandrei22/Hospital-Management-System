package com.example.hospital.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patients")
public class Patient implements HasId {
    @Id
    @Column(length = 50)
    private String id;


    @NotBlank(message = "Numele pacientului este obligatoriu")
    @Size(min = 3, max = 100, message = "Numele trebuie sa aiba intre 3 si 100 de caractere")
    private String name;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "patient_appointments", joinColumns = @JoinColumn(name = "patient_id"))
    @Column(name = "appointment_id")
    private List<String> appointments;

    @NotBlank(message = "Email-ul este obligatoriu")
    @Email(message = "Adresa de email nu este valida")
    private String email;

    @NotBlank(message = "Numarul de telefon este obligatoriu")
    @Pattern(regexp = "^[0-9+\\-\\s]{10,15}$", message = "Numarul de telefon trebuie sa aiba 10-15 cifre")
    @Column(name = "phone_number")
    private String phoneNumber;

    public Patient() {
        this.appointments = new ArrayList<>();
    }

    public Patient(String id, String name, String email, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.appointments = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<String> appointments) {
        this.appointments = appointments;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}