package com.example.hospital.service;

import com.example.hospital.model.Department;
import com.example.hospital.model.Hospital;
import com.example.hospital.model.Room;
import com.example.hospital.repository.DepartmentRepository;
import com.example.hospital.repository.HospitalRepository;
import com.example.hospital.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class HospitalService {
    private final HospitalRepository hospitalRepository;
    private final DepartmentRepository departmentRepository;
    private final RoomRepository roomRepository;

    public HospitalService(HospitalRepository hospitalRepository,
                           DepartmentRepository departmentRepository,
                           RoomRepository roomRepository) {
        this.hospitalRepository = hospitalRepository;
        this.departmentRepository = departmentRepository;
        this.roomRepository = roomRepository;
    }

    public void saveHospital(Hospital hospital) {
        for (Hospital existing : hospitalRepository.findAll()) {
            boolean sameId = hospital.getId() != null && hospital.getId().equals(existing.getId());
            if (!sameId &&
                    existing.getName().equalsIgnoreCase(hospital.getName().trim()) &&
                    existing.getCity().equalsIgnoreCase(hospital.getCity().trim())) {
                throw new IllegalArgumentException("Eroare: Exista deja un spital cu acest nume in orasul " + hospital.getCity() + "!");
            }
        }
        if (hospital.getId() != null && !hospital.getId().trim().isEmpty()) {
            Hospital existing = hospitalRepository.findById(hospital.getId());
            if (existing != null) {
                hospital.setDepartments(hospital.getDepartments());
                hospital.setRooms(hospital.getRooms());
            }
        }
        hospitalRepository.save(hospital);
    }

    public Hospital getHospitalById(String id) {
        return hospitalRepository.findById(id);
    }

    public List<Hospital> getAllHospital() {
        return hospitalRepository.findAll();
    }

    private Comparator<Hospital> buildComparator(String field, String dir) {
        Comparator<Hospital> comp = switch (field != null ? field : "name") {
            case "city" -> Comparator.comparing(Hospital::getCity, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "emergencyHotline" -> Comparator.comparing(Hospital::getEmergencyHotline, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "id" -> Comparator.comparing(Hospital::getId, SortUtils.naturalIdComparator());
            default -> Comparator.comparing(Hospital::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
        };
        if ("desc".equalsIgnoreCase(dir)) {
            comp = comp.reversed();
        }
        return comp;
    }

    public List<Hospital> searchHospitals(String name, String city, String emergencyHotline,
                                          String sortField, String sortDir, String sortField2, String sortDir2) {
        Comparator<Hospital> comparator = buildComparator(sortField, sortDir);
        if (sortField2 != null && !sortField2.isBlank()) {
            comparator = comparator.thenComparing(buildComparator(sortField2, sortDir2));
        }

        return hospitalRepository.findAll().stream()
                .filter(h -> name == null || name.isBlank() || (h.getName() != null && h.getName().toLowerCase().contains(name.trim().toLowerCase())))
                .filter(h -> city == null || city.isBlank() || (h.getCity() != null && h.getCity().toLowerCase().contains(city.trim().toLowerCase())))
                .filter(h -> emergencyHotline == null || emergencyHotline.isBlank() || (h.getEmergencyHotline() != null && h.getEmergencyHotline().toLowerCase().contains(emergencyHotline.trim().toLowerCase())))
                .sorted(comparator)
                .toList();
    }

    public void deleteHospital(String id) {
        for (Department d : departmentRepository.findAll()) {
            if (id.equals(d.getHospitalId())) {
                throw new IllegalArgumentException("Eroare: Nu poti sterge spitalul deoarece are departamente asociate!");
            }
        }
        for (Room r : roomRepository.findAll()) {
            if (id.equals(r.getHospitalId())) {
                throw new IllegalArgumentException("Eroare: Nu poti sterge spitalul deoarece are camere asociate!");
            }
        }
        hospitalRepository.delete(id);
    }
}