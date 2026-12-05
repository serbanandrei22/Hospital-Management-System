package com.example.hospital.repository.file;

import com.example.hospital.repository.DoctorRepository;
import com.example.hospital.model.Doctor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("file")
public class FileDoctorRepository extends InFileRepository<Doctor> implements DoctorRepository {
    public FileDoctorRepository(){
        super("src/main/resources/data/Doctor.json", Doctor.class);
    }
}
