package com.example.hospital.repository.jpa;

import com.example.hospital.model.MedicalStaffAppointment;
import com.example.hospital.repository.MedicalStaffAppointmentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

interface SpringDataMedicalStaffAppointmentJpa extends JpaRepository<MedicalStaffAppointment, String> {}

@Repository
@Profile("mysql")
public class JpaMedicalStaffAppointmentRepository extends JpaBaseRepository<MedicalStaffAppointment> implements MedicalStaffAppointmentRepository {
    public JpaMedicalStaffAppointmentRepository(SpringDataMedicalStaffAppointmentJpa jpaRepository) {
        super(jpaRepository);
    }
}