package com.example.hospital.repository.jpa;


import com.example.hospital.model.Appointment;
import com.example.hospital.repository.AppointmentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

interface SpringDataAppointmentJpa extends JpaRepository<Appointment,String>{
    List<Appointment> findByPatientId(String patientId);
}

@Repository
@Profile("mysql")
public class JpaAppointmentRepository extends JpaBaseRepository<Appointment> implements AppointmentRepository {
    private final SpringDataAppointmentJpa appointmentJpa;

    public JpaAppointmentRepository(SpringDataAppointmentJpa jpaRepository){
        super(jpaRepository);
        this.appointmentJpa=jpaRepository;
    }
    @Override
    public List<Appointment> findByPatientId(String patientId){
        if(patientId==null) return List.of();
        return appointmentJpa.findByPatientId(patientId);
    }
}
