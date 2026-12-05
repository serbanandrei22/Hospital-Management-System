package com.example.hospital.repository.memory;


import com.example.hospital.model.Hospital;
import com.example.hospital.repository.HospitalRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("memory")
public class MemoryHospitalRepository extends InMemoryRepository<Hospital> implements HospitalRepository {
}
