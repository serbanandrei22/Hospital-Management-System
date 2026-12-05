package com.example.hospital.model;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@MappedSuperclass
public abstract class MedicalStaff implements HasId {
    @Id
    @Column(length = 50)
    private String id;

    @NotBlank(message = "Numele este obligatoriu")
    @Size(min = 3, max = 100, message = "Numele trebuie sa aiba intre 3 si 100 de caractere")
    private String name;
    @ElementCollection(fetch = FetchType.EAGER)
    @Column(name = "appointment_id")
    private List<String> appointments;

    @NotBlank(message = "Departamentul este obligatoriu")
    @Column(name = "department_id")
    private String departmentId;
    public MedicalStaff(){
        this.appointments=new ArrayList<>();
    }
    public MedicalStaff(String id,String name,String departmentID){
        this.id=id;
        this.name=name;
        this.departmentId=departmentID;
        this.appointments=new ArrayList<>();
    }
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id=id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public List<String> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<String> appointments) {
        this.appointments = appointments;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
}
