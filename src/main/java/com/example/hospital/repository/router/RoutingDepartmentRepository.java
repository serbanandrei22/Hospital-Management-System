package com.example.hospital.repository.router;

import com.example.hospital.config.StorageContext;
import com.example.hospital.model.Department;
import com.example.hospital.repository.DepartmentRepository;
import com.example.hospital.repository.file.FileDepartmentRepository;
import com.example.hospital.repository.jpa.JpaDepartmentRepository;
import com.example.hospital.repository.memory.MemoryDepartmentRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class RoutingDepartmentRepository implements DepartmentRepository {
    private final StorageContext storageContext;
    private final MemoryDepartmentRepository memoryRepo;
    private final FileDepartmentRepository fileRepo;
    private final JpaDepartmentRepository jpaRepo;

    public RoutingDepartmentRepository(StorageContext storageContext,
                                       MemoryDepartmentRepository memoryRepo,
                                       FileDepartmentRepository fileRepo,
                                       JpaDepartmentRepository jpaRepo) {
        this.storageContext = storageContext;
        this.memoryRepo = memoryRepo;
        this.fileRepo = fileRepo;
        this.jpaRepo = jpaRepo;
    }

    private DepartmentRepository current() {
        return switch (storageContext.getCurrentMode()) {
            case "memory" -> memoryRepo;
            case "mysql" -> jpaRepo;
            default -> fileRepo;
        };
    }

    @Override public void save(Department object) { current().save(object); }
    @Override public List<Department> findAll() { return current().findAll(); }
    @Override public Department findById(String id) { return current().findById(id); }
    @Override public void delete(String id) { current().delete(id); }
}