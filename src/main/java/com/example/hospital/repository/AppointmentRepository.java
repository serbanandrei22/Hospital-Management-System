package com.example.hospital.repository;

import com.example.hospital.model.Appointment;
import com.example.hospital.repository.file.InFileRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

public interface AppointmentRepository extends BaseRepository<Appointment>{
    List<Appointment> findByPatientId(String patientID);
}