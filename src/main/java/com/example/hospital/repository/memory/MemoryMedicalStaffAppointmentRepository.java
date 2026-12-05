package com.example.hospital.repository.memory;

import com.example.hospital.model.MedicalStaffAppointment;
import com.example.hospital.repository.MedicalStaffAppointmentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("memory")
public class MemoryMedicalStaffAppointmentRepository extends InMemoryRepository<MedicalStaffAppointment> implements MedicalStaffAppointmentRepository {
}