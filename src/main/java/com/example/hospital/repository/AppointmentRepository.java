package com.example.hospital.repository;

import com.example.hospital.model.Appointment;
import com.example.hospital.repository.file.InFileRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AppointmentRepository extends InFileRepository<Appointment> {
    public AppointmentRepository(){
        super("src/main/resources/data/appointment.json",Appointment.class);
    }
    public List<Appointment> findByPatientId(String patientId){
        List<Appointment> result = new ArrayList<>();
        for(Appointment appointment: this.findAll()){
            if(appointment.getPatientId() != null && appointment.getPatientId().equals(patientId)){
                result.add(appointment);
            }
        }
        return result;
    }
}
