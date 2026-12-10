package com.example.hospital.repository.router;

import com.example.hospital.config.StorageContext;
import com.example.hospital.model.Appointment;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.file.FileAppointmentRepository;
import com.example.hospital.repository.jpa.JpaAppointmentRepository;
import com.example.hospital.repository.memory.MemoryAppointmentRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class RoutingAppointmentRepository implements AppointmentRepository {
    private final StorageContext storageContext;
    private final MemoryAppointmentRepository memoryRepo;
    private final FileAppointmentRepository fileRepo;
    private final JpaAppointmentRepository jpaRepo;

    public RoutingAppointmentRepository(StorageContext storageContext,
                                        MemoryAppointmentRepository memoryRepo,
                                        FileAppointmentRepository fileRepo,
                                        JpaAppointmentRepository jpaRepo) {
        this.storageContext = storageContext;
        this.memoryRepo = memoryRepo;
        this.fileRepo = fileRepo;
        this.jpaRepo = jpaRepo;
    }

    private AppointmentRepository current() {
        return switch (storageContext.getCurrentMode()) {
            case "memory" -> memoryRepo;
            case "mysql" -> jpaRepo;
            default -> fileRepo;
        };
    }

    @Override public void save(Appointment object) { current().save(object); }
    @Override public List<Appointment> findAll() { return current().findAll(); }
    @Override public Appointment findById(String id) { return current().findById(id); }
    @Override public void delete(String id) { current().delete(id); }
    @Override public List<Appointment> findByPatientId(String patientId) { return current().findByPatientId(patientId); }
}