package com.example.hospital.repository;

import com.example.hospital.model.Hospital;
import com.example.hospital.repository.file.InFileRepository;
import org.springframework.stereotype.Repository;

public interface HospitalRepository extends BaseRepository<Hospital>{}