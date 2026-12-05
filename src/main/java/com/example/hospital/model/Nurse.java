package com.example.hospital.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "nurses")
public class Nurse extends MedicalStaff {

    public enum QualificationLevel {
        REGISTERED_NURSE,
        PRACTICAL_NURSE
    }

    @NotNull(message = "Nivelul de calificare este obligatoriu")
    @Enumerated(EnumType.STRING)
    @Column(name = "qualification_level")
    private QualificationLevel qualificationLevel;

    public Nurse(){
        super();
    }
    public Nurse(String id,String name,String departmentId,QualificationLevel qualificationLevel){
        super(id,name,departmentId);
        this.qualificationLevel=qualificationLevel;
    }
    public QualificationLevel getQualificationLevel(){
        return qualificationLevel;
    }
    public void setQualificationLevel(QualificationLevel qualificationLevel){
        this.qualificationLevel=qualificationLevel;
    }
}
