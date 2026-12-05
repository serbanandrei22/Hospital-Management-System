package com.example.hospital.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "rooms")
public class Room implements HasId {
    public enum RoomStatus{
        AVAILABLE,
        OCCUPIED
    }
    @Id
    @Column(length = 50)
    private String id;


    @NotBlank(message = "Selectarea unui spital este obligatorie")
    @Column(name = "hospital_id")
    private String hospitalId;

    @Positive(message = "Capacitatea camerei trebuie sa fie un numar pozitiv")
    @Max(value = 20, message = "Capacitatea maxima este de 20 de paturi")
    private double capacity;

    @NotBlank(message = "Numarul camerei este obligatoriu")
    @Size(max = 20, message = "Numarul camerei poate avea maxim 20 de caractere")
    private String number;

    @NotNull(message = "Statusul camerei este obligatoriu")
    @Enumerated(EnumType.STRING)
    private RoomStatus status;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "room_appointments", joinColumns = @JoinColumn(name = "room_id"))
    @Column(name = "appointment_id")
    private List<String> appointments;


    @Min(value = 0, message = "Etajul nu poate fi negativ")
    @Max(value = 50, message = "Etajul nu poate depasi 50")
    @Column(name = "floor_number")
    private int floorNumber;

    public Room() {
        this.appointments = new ArrayList<>();}

    public Room(String id, String hospitalId, double capacity, String number, RoomStatus status, int floorNumber) {
        this.id = id;
        this.hospitalId = hospitalId;
        this.capacity = capacity;
        this.number = number;
        this.status = status;
        this.floorNumber = floorNumber;
        this.appointments = new ArrayList<>();}

    public String getId() {
        return id;}
    public void setId(String id) {
        this.id = id;}
    public String getHospitalId() {
        return hospitalId;}
    public void setHospitalId(String hospitalId) {
        this.hospitalId = hospitalId;}
    public double getCapacity() {
        return capacity;}
    public void setCapacity(double capacity) {
        this.capacity = capacity;}
    public String getNumber() {
        return number;}
    public void setNumber(String number) {
        this.number = number;}
    public RoomStatus getStatus() {
        return status;}
    public void setStatus(RoomStatus status) {
        this.status = status;}
    public List<String> getAppointments() {
        return appointments;}
    public void setAppointments(List<String> appointments) {
        this.appointments = appointments;}
    public int getFloorNumber() {
        return floorNumber;}
    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;}
}