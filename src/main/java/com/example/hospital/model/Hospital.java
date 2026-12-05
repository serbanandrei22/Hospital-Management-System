package com.example.hospital.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="hospitals")
public class Hospital implements HasId {

    @Id
    @Column(length = 50)
    private String id;

    @NotBlank(message = "Numele spitalului este obligatoriu")
    @Size(min = 3, max = 100, message = "Numele trebuie sa aiba intre 3 si 100 de caractere")
    private String name;

    @NotBlank(message = "Orasul este obligatoriu")
    @Size(min=2,max=50,message = "Orasul trebuie sa aiba intre 2 si 50 caractere")
    private String city;

    @NotBlank(message = "Numarul de urgenta este obligatoriu")
    @Pattern(regexp = "^[0-9+\\-\\s]{6,20}$", message = "Format invalid pentru numarul de urgenta")
    @Column(name = "emergency_hotline")
    private String emergencyHotline;//adaugata in plus

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "hospital_departments", joinColumns = @JoinColumn(name = "hospital_id"))
    @Column(name = "department_id")
    private List<String> departments;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "hospital_rooms", joinColumns = @JoinColumn(name = "hospital_id"))
    @Column(name = "room_id")
    private List<String> rooms;

    public Hospital() {
        this.departments = new ArrayList<>();
        this.rooms = new ArrayList<>();
    }

    public Hospital(String id, String name, String city, String emergencyHotline) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.emergencyHotline = emergencyHotline;
        this.departments = new ArrayList<>();
        this.rooms = new ArrayList<>();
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getEmergencyHotline() {
        return emergencyHotline;
    }

    public void setEmergencyHotline(String emergencyHotline) {
        this.emergencyHotline = emergencyHotline;
    }
    public List<String> getDepartments(){return departments;}
    public void setDepartments(List<String> departments){this.departments=departments;}

    public List<String> getRooms(){return rooms;}
    public void setRooms(List<String> rooms){this.rooms=rooms;}
}

