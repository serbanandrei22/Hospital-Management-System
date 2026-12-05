package com.example.hospital.repository.memory;


import com.example.hospital.model.Appointment;
import com.example.hospital.repository.AppointmentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("memory")
public class MemoryAppointmentRepository extends InMemoryRepository<Appointment> implements AppointmentRepository {

    public List<Appointment> findByPatientId(String pacientId){
        List<Appointment> result=new ArrayList<>();
        for(Appointment appointment:this.findAll()){
            if(appointment.getPatientId()!=null && appointment.getPatientId().equals(pacientId)){
                result.add(appointment);
            }
        }
        return result;
    }
}
