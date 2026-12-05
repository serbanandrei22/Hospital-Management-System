package com.example.hospital.repository.file;

import com.example.hospital.model.Department;
import com.example.hospital.repository.BaseRepository;
import com.example.hospital.repository.DepartmentRepository;
import org.springframework.boot.autoconfigure.preinitialize.BackgroundPreinitializer;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("file")
public class FileDepartmentRepository extends InFileRepository<Department> implements DepartmentRepository {
    public FileDepartmentRepository(){
        super("src/main/resources/data/Department.json", Department.class);
    }
}
