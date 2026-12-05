package com.example.hospital.repository.memory;

import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("memory")
public class MemoryPatientRepository extends InMemoryRepository<Patient> implements PatientRepository {
}