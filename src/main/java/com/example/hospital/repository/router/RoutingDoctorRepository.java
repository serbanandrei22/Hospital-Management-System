package com.example.hospital.repository.router;

import com.example.hospital.config.StorageContext;
import com.example.hospital.model.Doctor;
import com.example.hospital.repository.DoctorRepository;
import com.example.hospital.repository.file.FileDoctorRepository;
import com.example.hospital.repository.jpa.JpaDoctorRepository;
import com.example.hospital.repository.memory.MemoryDoctorRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class RoutingDoctorRepository implements DoctorRepository {
    private final StorageContext storageContext;
    private final MemoryDoctorRepository memoryRepo;
    private final FileDoctorRepository fileRepo;
    private final JpaDoctorRepository jpaRepo;

    public RoutingDoctorRepository(StorageContext storageContext,
                                   MemoryDoctorRepository memoryRepo,
                                   FileDoctorRepository fileRepo,
                                   JpaDoctorRepository jpaRepo) {
        this.storageContext = storageContext;
        this.memoryRepo = memoryRepo;
        this.fileRepo = fileRepo;
        this.jpaRepo = jpaRepo;
    }

    private DoctorRepository current() {
        return switch (storageContext.getCurrentMode()) {
            case "memory" -> memoryRepo;
            case "mysql" -> jpaRepo;
            default -> fileRepo;
        };
    }

    @Override public void save(Doctor object) { current().save(object); }
    @Override public List<Doctor> findAll() { return current().findAll(); }
    @Override public Doctor findById(String id) { return current().findById(id); }
    @Override public void delete(String id) { current().delete(id); }
}