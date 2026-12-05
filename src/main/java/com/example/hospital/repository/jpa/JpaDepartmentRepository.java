package com.example.hospital.repository.jpa;


import com.example.hospital.model.Department;
import com.example.hospital.repository.DepartmentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

interface SpringDataDepartmentJpa extends JpaRepository<Department,String> {}

@Repository
@Profile("mysql")
public class JpaDepartmentRepository extends JpaBaseRepository<Department> implements DepartmentRepository {
    public JpaDepartmentRepository(SpringDataDepartmentJpa jpaRepository){
        super(jpaRepository);
    }

}
