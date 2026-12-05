package com.example.hospital.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;

@Entity
@Table(name="doctors")
public class Doctor extends MedicalStaff{


    @NotBlank(message = "Numarul de licenta este obligatoriu")
    @Pattern(regexp = "^[A-Za-z0-9\\-]{4,20}$", message = "Licenta trebuie sa contina 4-20 caractere alfanumerice")
    @Column(name="license_number")
    private String licenseNumber;

    public Doctor(){
        super();
    }
    public Doctor(String id,String name,String departmentId,String licenseNumber){
        super(id,name,departmentId);
        this.licenseNumber=licenseNumber;
    }
    public String getLicenseNumber(){
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber){
        this.licenseNumber=licenseNumber;
    }
}
