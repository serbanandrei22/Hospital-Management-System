package com.example.hospital.repository.memory;


import com.example.hospital.model.Department;
import com.example.hospital.repository.DepartmentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("memory")
public class MemoryDepartmentRepository extends InMemoryRepository<Department> implements DepartmentRepository {
}
