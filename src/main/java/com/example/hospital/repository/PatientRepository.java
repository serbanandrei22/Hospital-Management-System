package com.example.hospital.repository;

import com.example.hospital.model.Patient;
import com.example.hospital.repository.file.InFileRepository;
import org.springframework.stereotype.Repository;


@Repository
public class PatientRepository extends InFileRepository<Patient> {

    public PatientRepository() {
        super("src/main/resources/data/Patient.json", Patient.class);
    }
}