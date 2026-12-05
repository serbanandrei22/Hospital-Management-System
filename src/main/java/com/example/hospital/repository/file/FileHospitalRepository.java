package com.example.hospital.repository.file;

import com.example.hospital.model.Hospital;
import com.example.hospital.repository.HospitalRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("file")
public class FileHospitalRepository extends InFileRepository<Hospital> implements HospitalRepository{
    public FileHospitalRepository(){
        super("src/main/resources/data/Hospital.json", Hospital.class);
    }


}
