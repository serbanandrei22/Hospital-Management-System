package com.example.hospital.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="doctors")
public class Doctor extends MedicalStaff{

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
