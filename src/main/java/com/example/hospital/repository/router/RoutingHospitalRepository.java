package com.example.hospital.repository.router;

import com.example.hospital.config.StorageContext;
import com.example.hospital.model.Hospital;
import com.example.hospital.repository.HospitalRepository;
import com.example.hospital.repository.file.FileHospitalRepository;
import com.example.hospital.repository.jpa.JpaHospitalRepository;
import com.example.hospital.repository.memory.MemoryHospitalRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class RoutingHospitalRepository implements HospitalRepository {
    private final StorageContext storageContext;
    private final MemoryHospitalRepository memoryRepo;
    private final FileHospitalRepository fileRepo;
    private final JpaHospitalRepository jpaRepo;

    public RoutingHospitalRepository(StorageContext storageContext,
                                     MemoryHospitalRepository memoryRepo,
                                     FileHospitalRepository fileRepo,
                                     JpaHospitalRepository jpaRepo) {
        this.storageContext = storageContext;
        this.memoryRepo = memoryRepo;
        this.fileRepo = fileRepo;
        this.jpaRepo = jpaRepo;
    }

    private HospitalRepository current() {
        return switch (storageContext.getCurrentMode()) {
            case "memory" -> memoryRepo;
            case "mysql" -> jpaRepo;
            default -> fileRepo;
        };
    }

    @Override public void save(Hospital object) { current().save(object); }
    @Override public List<Hospital> findAll() { return current().findAll(); }
    @Override public Hospital findById(String id) { return current().findById(id); }
    @Override public void delete(String id) { current().delete(id); }
}