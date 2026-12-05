package com.example.hospital.repository;

import com.example.hospital.model.Department;
import com.example.hospital.repository.file.InFileRepository;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository extends InFileRepository<Department> {
    public DepartmentRepository(){
        super("src/main/resources/data/Department.json",Department.class);
    }
}
