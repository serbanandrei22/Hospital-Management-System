package com.example.hospital.repository.file;

import com.example.hospital.model.Nurse;
import com.example.hospital.repository.NurseRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("file")
public class FileNurseRepository extends InFileRepository<Nurse> implements NurseRepository {
    public FileNurseRepository() {
        super("src/main/resources/data/Nurse.json", Nurse.class);
    }
}