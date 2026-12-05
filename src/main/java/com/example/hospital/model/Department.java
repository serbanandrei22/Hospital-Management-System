package com.example.hospital.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.*;

@Entity
@Table(name="departments")
public class Department implements HasId {

    @Id
    @Column(length=50)
    private String id;

    @NotBlank(message = "Numele departamentului este obligatoriu")
    @Size(min=2,max=80,message = "Numele departamentului trebuie sa aiba intre 2 si 80 caractere")
    private String name;

    @NotBlank(message = "Selectarea unui spital este obligatorie")
    @Column(name="hospital_id")
    private String hospitalId;

    public Department(){}
    public Department(String id,String name,String hospitalId){
        this.id=id;
        this.name=name;
        this.hospitalId=hospitalId;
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
    public String getHospitalId(){
        return hospitalId;
    }
    public void setHospitalId(String hospitalId){
        this.hospitalId=hospitalId;
    }
}
