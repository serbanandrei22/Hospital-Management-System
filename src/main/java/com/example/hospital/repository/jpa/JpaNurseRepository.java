package com.example.hospital.repository.jpa;

import com.example.hospital.model.Nurse;
import com.example.hospital.repository.NurseRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

interface SpringDataNurseJpa extends JpaRepository<Nurse, String> {}

@Repository
@Profile("mysql")
public class JpaNurseRepository extends JpaBaseRepository<Nurse> implements NurseRepository {
    public JpaNurseRepository(SpringDataNurseJpa jpaRepository) {
        super(jpaRepository);
    }
}