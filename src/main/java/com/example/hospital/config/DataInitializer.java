package com.example.hospital.config;

import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StorageContext storageContext;
    private final HospitalRepository hospitalRepository;
    private final DepartmentRepository departmentRepository;
    private final RoomRepository roomRepository;
    private final DoctorRepository doctorRepository;
    private final NurseRepository nurseRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicalStaffAppointmentRepository medicalStaffAppointmentRepository;

    public DataInitializer(
            StorageContext storageContext,
            HospitalRepository hospitalRepository,
            DepartmentRepository departmentRepository,
            RoomRepository roomRepository,
            DoctorRepository doctorRepository,
            NurseRepository nurseRepository,
            PatientRepository patientRepository,
            AppointmentRepository appointmentRepository,
            MedicalStaffAppointmentRepository medicalStaffAppointmentRepository) {
        this.storageContext = storageContext;
        this.hospitalRepository = hospitalRepository;
        this.departmentRepository = departmentRepository;
        this.roomRepository = roomRepository;
        this.doctorRepository = doctorRepository;
        this.nurseRepository = nurseRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.medicalStaffAppointmentRepository = medicalStaffAppointmentRepository;
    }

    @Override
    public void run(String... args) {
        for (String mode : Arrays.asList("memory", "file", "mysql")) {
            storageContext.setOverrideMode(mode);
            try {
                seedDataIfEmpty();
            } catch (Exception ignored) {
            }
        }
        storageContext.setOverrideMode(null);
    }

    private void seedDataIfEmpty() {
        if (!hospitalRepository.findAll().isEmpty()) {
            return;
        }

        List<Hospital> hospitals = Arrays.asList(
                new Hospital("1", "Spitalul Clinic Judetean", "Cluj-Napoca", "0264-597-852"),
                new Hospital("2", "Spitalul Universitar de Urgenta", "Bucuresti", "021-318-0522"),
                new Hospital("3", "Spitalul Clinic de Recuperare", "Cluj-Napoca", "0264-453-131"),
                new Hospital("4", "Spitalul Clinic Municipal", "Timisoara", "0256-200-048"),
                new Hospital("5", "Spitalul Judetean Satu-Mare", "Satu Mare", "0232-240-822"),
                new Hospital("6", "Spitalul Clinic Judetean Brasov", "Brasov", "0268-320-022"),
                new Hospital("7", "Spitalul Clinic de Urgenta Constanta", "Constanta", "0241-662-222"),
                new Hospital("8", "Spitalul Clinic Judetean Sibiu", "Sibiu", "0269-215-050"),
                new Hospital("9", "Spitalul Clinic Judetean Oradea", "Oradea", "0259-434-406"),
                new Hospital("10", "Institutul Inimii Niculae Stancioiu", "Cluj-Napoca", "0264-591-941")
        );

        List<Department> departments = Arrays.asList(
                new Department("1", "Cardiologie", "1"),
                new Department("2", "Neurologie", "1"),
                new Department("3", "Chirurgie Generala", "2"),
                new Department("4", "Ortopedie", "3"),
                new Department("5", "Pediatrie", "4"),
                new Department("6", "Oftalmologie", "5"),
                new Department("7", "Dermatologie", "6"),
                new Department("8", "Oncologie", "7"),
                new Department("9", "Pneumologie", "8"),
                new Department("10", "Urgente UPU", "10")
        );

        hospitals.get(0).getDepartments().addAll(Arrays.asList("1", "2"));
        hospitals.get(1).getDepartments().add("3");
        hospitals.get(2).getDepartments().add("4");
        hospitals.get(3).getDepartments().add("5");
        hospitals.get(4).getDepartments().add("6");
        hospitals.get(5).getDepartments().add("7");
        hospitals.get(6).getDepartments().add("8");
        hospitals.get(7).getDepartments().add("9");
        hospitals.get(9).getDepartments().add("10");

        List<Room> rooms = Arrays.asList(
                new Room("1", "1", 2.0, "101", Room.RoomStatus.OCCUPIED, 1),
                new Room("2", "1", 3.0, "102", Room.RoomStatus.AVAILABLE, 1),
                new Room("3", "2", 2.0, "201", Room.RoomStatus.OCCUPIED, 2),
                new Room("4", "3", 4.0, "202", Room.RoomStatus.AVAILABLE, 2),
                new Room("5", "4", 2.0, "301", Room.RoomStatus.OCCUPIED, 3),
                new Room("6", "5", 1.0, "302", Room.RoomStatus.AVAILABLE, 3),
                new Room("7", "6", 3.0, "401", Room.RoomStatus.AVAILABLE, 4),
                new Room("8", "7", 2.0, "402", Room.RoomStatus.OCCUPIED, 4),
                new Room("9", "8", 2.0, "501", Room.RoomStatus.AVAILABLE, 5),
                new Room("10", "10", 1.0, "502", Room.RoomStatus.AVAILABLE, 5)
        );

        hospitals.get(0).getRooms().addAll(Arrays.asList("1", "2"));
        hospitals.get(1).getRooms().add("3");
        hospitals.get(2).getRooms().add("4");
        hospitals.get(3).getRooms().add("5");
        hospitals.get(4).getRooms().add("6");
        hospitals.get(5).getRooms().add("7");
        hospitals.get(6).getRooms().add("8");
        hospitals.get(7).getRooms().add("9");
        hospitals.get(9).getRooms().add("10");

        List<Doctor> doctors = Arrays.asList(
                new Doctor("1", "Dr. Palage Serban", "1", "MED-1001"),
                new Doctor("2", "Dr. Szabo Cristian", "2", "MED-1002"),
                new Doctor("3", "Dr. George Calinescu", "3", "MED-1003"),
                new Doctor("4", "Dr. Calin Georgescu", "4", "MED-1004"),
                new Doctor("5", "Dr. Nicusor Dan", "5", "MED-1005"),
                new Doctor("6", "Dr. Orban Rares", "6", "MED-1006"),
                new Doctor("7", "Dr. Vlad Munteanu", "7", "MED-1007"),
                new Doctor("8", "Dr. Ana Stoica", "8", "MED-1008"),
                new Doctor("9", "Dr. Malanca Ana-Maria", "9", "MED-1009"),
                new Doctor("10", "Dr. Laura Vasile", "10", "MED-1010")
        );

        List<Nurse> nurses = Arrays.asList(
                new Nurse("1", "As. Gabriela Marin", "1", Nurse.QualificationLevel.REGISTERED_NURSE),
                new Nurse("2", "As. Diana Dobre", "2", Nurse.QualificationLevel.PRACTICAL_NURSE),
                new Nurse("3", "As. Bianca Matei", "3", Nurse.QualificationLevel.REGISTERED_NURSE),
                new Nurse("4", "As. Andreea Lazar", "4", Nurse.QualificationLevel.REGISTERED_NURSE),
                new Nurse("5", "As. Sorina Gheorghe", "5", Nurse.QualificationLevel.PRACTICAL_NURSE),
                new Nurse("6", "As. Alina Nistor", "6", Nurse.QualificationLevel.REGISTERED_NURSE),
                new Nurse("7", "As. Raluca Toma", "7", Nurse.QualificationLevel.PRACTICAL_NURSE),
                new Nurse("8", "As. Monica Barbu", "8", Nurse.QualificationLevel.REGISTERED_NURSE),
                new Nurse("9", "As. Oana Enache", "9", Nurse.QualificationLevel.PRACTICAL_NURSE),
                new Nurse("10", "As. Camelia Sandu", "10", Nurse.QualificationLevel.REGISTERED_NURSE)
        );

        List<Patient> patients = Arrays.asList(
                new Patient("1", "Cristiano Ronaldo", "cr7@email.ro", "0721111001"),
                new Patient("2", "Simona Halep", "simona.halep@email.ro", "0721111002"),
                new Patient("3", "David Popovici", "david.popovici@email.ro", "0721111003"),
                new Patient("4", "Irina Rimes", "irina.rimes@email.ro", "0721111004"),
                new Patient("5", "Tudor Chirila", "tudor.chirila@email.ro", "0721111005"),
                new Patient("6", "Cristina Neagu", "cristina.neagu@email.ro", "0721111006"),
                new Patient("7", "Lionel Messi", "lmessi10@email.ro", "0721111007"),
                new Patient("8", "Horia Tecau", "horia.tecau@email.ro", "0721111008"),
                new Patient("9", "Nadia Comaneci", "nadia.comaneci@email.ro", "0721111009"),
                new Patient("10", "Gheorghe Hagi", "gheorghe.hagi@email.ro", "0721111010")
        );

        List<Appointment> appointments = Arrays.asList(
                new Appointment("1", "1", "1", LocalDate.now().plusDays(1), Appointment.AppointmentStatus.ACTIVE),
                new Appointment("2", "2", "2", LocalDate.now().plusDays(2), Appointment.AppointmentStatus.ACTIVE),
                new Appointment("3", "3", "3", LocalDate.now().plusDays(3), Appointment.AppointmentStatus.ACTIVE),
                new Appointment("4", "4", "4", LocalDate.now().minusDays(5), Appointment.AppointmentStatus.COMPLETED),
                new Appointment("5", "5", "5", LocalDate.now().plusDays(4), Appointment.AppointmentStatus.ACTIVE),
                new Appointment("6", "6", "6", LocalDate.now().minusDays(2), Appointment.AppointmentStatus.COMPLETED),
                new Appointment("7", "7", "7", LocalDate.now().plusDays(5), Appointment.AppointmentStatus.ACTIVE),
                new Appointment("8", "8", "8", LocalDate.now().plusDays(6), Appointment.AppointmentStatus.ACTIVE),
                new Appointment("9", "9", "9", LocalDate.now().minusDays(10), Appointment.AppointmentStatus.COMPLETED),
                new Appointment("10", "10", "10", LocalDate.now().plusDays(7), Appointment.AppointmentStatus.ACTIVE)
        );

        List<MedicalStaffAppointment> staffAppointments = Arrays.asList(
                new MedicalStaffAppointment("1", "1", "1"),
                new MedicalStaffAppointment("2", "2", "2"),
                new MedicalStaffAppointment("3", "3", "3"),
                new MedicalStaffAppointment("4", "4", "4"),
                new MedicalStaffAppointment("5", "5", "5"),
                new MedicalStaffAppointment("6", "6", "6"),
                new MedicalStaffAppointment("7", "7", "7"),
                new MedicalStaffAppointment("8", "8", "8"),
                new MedicalStaffAppointment("9", "9", "9"),
                new MedicalStaffAppointment("10", "10", "10")
        );

        for (int i = 0; i < 10; i++) {
            Appointment app = appointments.get(i);
            Doctor doc = doctors.get(i);
            Nurse nurse = nurses.get(i);
            Patient patient = patients.get(i);
            Room room = rooms.get(i);

            app.getMedicalStaff().addAll(Arrays.asList(doc.getId(), nurse.getId()));
            doc.getAppointments().add(app.getId());
            nurse.getAppointments().add(app.getId());
            patient.getAppointments().add(app.getId());
            room.getAppointments().add(app.getId());
        }

        hospitals.forEach(hospitalRepository::save);
        departments.forEach(departmentRepository::save);
        rooms.forEach(roomRepository::save);
        doctors.forEach(doctorRepository::save);
        nurses.forEach(nurseRepository::save);
        patients.forEach(patientRepository::save);
        appointments.forEach(appointmentRepository::save);
        staffAppointments.forEach(medicalStaffAppointmentRepository::save);
    }
}