package com.example.hospital.repository.memory;


import com.example.hospital.model.Doctor;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("memory")
public class MemoryDoctorRepository extends InMemoryRepository<Doctor> implements DoctorRepository {

}
