package com.example.hospital.model;
import jakarta.persistence.*;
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

    @Column(name = "hospital_id")
    private String hospitalId;


    private double capacity;
    private String number;

    @Enumerated(EnumType.STRING)
    private RoomStatus status;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "room_appointments", joinColumns = @JoinColumn(name = "room_id"))
    @Column(name = "appointment_id")
    private List<String> appointments;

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