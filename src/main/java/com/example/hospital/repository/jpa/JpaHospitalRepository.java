package com.example.hospital.repository.jpa;


import com.example.hospital.model.Hospital;
import com.example.hospital.repository.HospitalRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


interface SpringDataHospitalJpa extends JpaRepository<Hospital,String>{}

@Repository
@Profile("mysql")
public class JpaHospitalRepository extends JpaBaseRepository<Hospital> implements HospitalRepository {
    public JpaHospitalRepository(SpringDataHospitalJpa jpaRepository){
        super(jpaRepository);

    }

}
