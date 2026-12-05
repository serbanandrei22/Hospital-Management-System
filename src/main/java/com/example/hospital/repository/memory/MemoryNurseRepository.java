package com.example.hospital.repository.memory;

import com.example.hospital.model.Nurse;
import com.example.hospital.repository.NurseRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("memory")
public class MemoryNurseRepository extends InMemoryRepository<Nurse> implements NurseRepository {
}