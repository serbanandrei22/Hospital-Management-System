package com.example.hospital.repository.jpa;


import com.example.hospital.model.Doctor;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


interface SpringDataDoctorJpa extends JpaRepository<Doctor,String>{}

@Repository
@Profile("mysql")
public class JpaDoctorRepository extends JpaBaseRepository<Doctor> implements DoctorRepository {
    public JpaDoctorRepository(SpringDataDoctorJpa jpaRepository){
        super(jpaRepository);
    }
}
