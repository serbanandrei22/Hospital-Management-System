package com.example.hospital.repository.file;

import com.example.hospital.model.MedicalStaffAppointment;
import com.example.hospital.repository.MedicalStaffAppointmentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("file")
public class FileMedicalStaffAppointmentRepository extends InFileRepository<MedicalStaffAppointment> implements MedicalStaffAppointmentRepository {
    public FileMedicalStaffAppointmentRepository() {
        super("src/main/resources/data/MedicalStaffAppointment.json", MedicalStaffAppointment.class);
    }
}