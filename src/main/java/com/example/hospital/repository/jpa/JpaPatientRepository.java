package com.example.hospital.repository.jpa;

import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

interface SpringDataPatientJpa extends JpaRepository<Patient, String> {}

@Repository
@Profile("mysql")
public class JpaPatientRepository extends JpaBaseRepository<Patient> implements PatientRepository {
    public JpaPatientRepository(SpringDataPatientJpa jpaRepository) {
        super(jpaRepository);
    }
}