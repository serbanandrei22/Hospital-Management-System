package com.example.hospital.repository.file;

import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.model.Appointment;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("file")
public class FileAppointmentRepository extends InFileRepository<Appointment> implements AppointmentRepository{
    public FileAppointmentRepository(){
        super("src/main/resources/data/appointment.json", Appointment.class);
    }

    @Override
    public List<Appointment> findByPatientId(String pacientId){
        List<Appointment> result =new ArrayList<>();
        for(Appointment appointment:this.findAll()){
            if(appointment.getPatientId()!=null && appointment.getPatientId().equals(pacientId)){
                result.add(appointment);
            }
        }
        return result;
    }
}
