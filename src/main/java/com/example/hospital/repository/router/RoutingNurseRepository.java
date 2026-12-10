package com.example.hospital.repository.router;

import com.example.hospital.config.StorageContext;
import com.example.hospital.model.Nurse;
import com.example.hospital.repository.NurseRepository;
import com.example.hospital.repository.file.FileNurseRepository;
import com.example.hospital.repository.jpa.JpaNurseRepository;
import com.example.hospital.repository.memory.MemoryNurseRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class RoutingNurseRepository implements NurseRepository {
    private final StorageContext storageContext;
    private final MemoryNurseRepository memoryRepo;
    private final FileNurseRepository fileRepo;
    private final JpaNurseRepository jpaRepo;

    public RoutingNurseRepository(StorageContext storageContext,
                                  MemoryNurseRepository memoryRepo,
                                  FileNurseRepository fileRepo,
                                  JpaNurseRepository jpaRepo) {
        this.storageContext = storageContext;
        this.memoryRepo = memoryRepo;
        this.fileRepo = fileRepo;
        this.jpaRepo = jpaRepo;
    }

    private NurseRepository current() {
        return switch (storageContext.getCurrentMode()) {
            case "memory" -> memoryRepo;
            case "mysql" -> jpaRepo;
            default -> fileRepo;
        };
    }

    @Override public void save(Nurse object) { current().save(object); }
    @Override public List<Nurse> findAll() { return current().findAll(); }
    @Override public Nurse findById(String id) { return current().findById(id); }
    @Override public void delete(String id) { current().delete(id); }
}