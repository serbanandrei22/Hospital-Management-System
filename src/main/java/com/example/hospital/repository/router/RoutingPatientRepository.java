package com.example.hospital.repository.router;

import com.example.hospital.config.StorageContext;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import com.example.hospital.repository.file.FilePatientRepository;
import com.example.hospital.repository.jpa.JpaPatientRepository;
import com.example.hospital.repository.memory.MemoryPatientRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class RoutingPatientRepository implements PatientRepository {
    private final StorageContext storageContext;
    private final MemoryPatientRepository memoryRepo;
    private final FilePatientRepository fileRepo;
    private final JpaPatientRepository jpaRepo;

    public RoutingPatientRepository(StorageContext storageContext,
                                    MemoryPatientRepository memoryRepo,
                                    FilePatientRepository fileRepo,
                                    JpaPatientRepository jpaRepo) {
        this.storageContext = storageContext;
        this.memoryRepo = memoryRepo;
        this.fileRepo = fileRepo;
        this.jpaRepo = jpaRepo;
    }

    private PatientRepository current() {
        return switch (storageContext.getCurrentMode()) {
            case "memory" -> memoryRepo;
            case "mysql" -> jpaRepo;
            default -> fileRepo;
        };
    }

    @Override public void save(Patient object) { current().save(object); }
    @Override public List<Patient> findAll() { return current().findAll(); }
    @Override public Patient findById(String id) { return current().findById(id); }
    @Override public void delete(String id) { current().delete(id); }
}