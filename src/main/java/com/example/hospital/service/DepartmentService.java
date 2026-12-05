package com.example.hospital.service;
import com.example.hospital.model.*;
import com.example.hospital.model.Doctor;
import com.example.hospital.model.Hospital;
import com.example.hospital.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final HospitalService hospitalService;
    private final DoctorRepository doctorRepository;
    private final NurseRepository nurseRepository;
    private final AppointmentRepository appointmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository,
                             HospitalService hospitalService,
                             DoctorRepository doctorRepository,
                             NurseRepository nurseRepository,
                             AppointmentRepository appointmentRepository) {
        this.departmentRepository = departmentRepository;
        this.hospitalService = hospitalService;
        this.doctorRepository = doctorRepository;
        this.nurseRepository = nurseRepository;
        this.appointmentRepository = appointmentRepository;
    }
    public void saveDepartment(Department department){
        Hospital h=hospitalService.getHospitalById(department.getHospitalId());
        if(h == null){
            throw new IllegalArgumentException("Eroare:Spitalul cu ID-ul "+department.getHospitalId()+" nu exista!");
        }
        for (Department existing:departmentRepository.findAll()){
            boolean sameId=department.getId() !=null && department.getId().equals(existing.getId());
            if(!sameId &&
            existing.getName().equalsIgnoreCase(department.getName().trim()) &&
            existing.getHospitalId().equals(department.getHospitalId().trim())){
                throw new IllegalArgumentException("Eroare:Acest departament exista deja in spitalul selectat");
            }
        }
        departmentRepository.save(department);
    }
    public Department getDepartmentById(String id){
        return departmentRepository.findById(id);
    }
    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }
    public void deleteDepartment(String id){
        for(Doctor doc:doctorRepository.findAll()){
            if(id.equals(doc.getDepartmentId())){
                throw new IllegalArgumentException("Eroare: Nu poti sterge departamentul deoarece are doctori asociati!");
            }
        }
        for (Nurse nurse:nurseRepository.findAll()){
            if(id.equals(nurse.getDepartmentId())){
                throw new IllegalArgumentException("Eroare: Nu poti sterge departamentul deoarece are asistente asociate!");
            }
        }
        for (Appointment app:appointmentRepository.findAll()){
            if(id.equals(app.getDepartmentId())){
                throw new IllegalArgumentException("Eroare: Nu poti sterge departamentul deoarece are programari asociate!");
            }
        }


        departmentRepository.delete(id);
    }

}
