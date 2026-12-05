package com.example.hospital.repository.file;

import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("file")
public class FilePatientRepository extends InFileRepository<Patient> implements PatientRepository {
    public FilePatientRepository() {
        super("src/main/resources/data/Patient.json", Patient.class);
    }
}