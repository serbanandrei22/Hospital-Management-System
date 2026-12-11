package com.example.hospital.service;

import com.example.hospital.model.Hospital;
import com.example.hospital.model.Room;
import com.example.hospital.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepository;
    private final HospitalService hospitalService;

    public RoomService(RoomRepository roomRepository, HospitalService hospitalService) {
        this.roomRepository = roomRepository;
        this.hospitalService = hospitalService;
    }

    public void saveRoom(Room room) {
        Hospital h = hospitalService.getHospitalById(room.getHospitalId());
        if (h == null) {
            throw new IllegalArgumentException("Eroare: Spitalul cu ID-ul " + room.getHospitalId() + " nu exista!");
        }
        for (Room existing : roomRepository.findAll()) {
            boolean sameId = room.getId() != null && room.getId().equals(existing.getId());
            if (!sameId
                    && existing.getNumber().equalsIgnoreCase(room.getNumber().trim())
                    && existing.getHospitalId().equals(room.getHospitalId().trim())) {
                throw new IllegalArgumentException("Eroare: Camera cu numarul " + room.getNumber() + " exista deja in acest spital!");
            }
        }
        roomRepository.save(room);
    }

    public Room getRoomById(String id) {
        return roomRepository.findById(id);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public List<Room> searchRooms(String number, String status, String hospitalId, Double minCapacity, String sortField, String sortDir) {
        Comparator<Room> comparator = switch (sortField != null ? sortField : "number") {
            case "floor", "floorNumber" -> Comparator.comparingInt(Room::getFloorNumber);
            case "capacity" -> Comparator.comparingDouble(Room::getCapacity);
            case "status" -> Comparator.comparing(r -> r.getStatus() != null ? r.getStatus().name() : "", String.CASE_INSENSITIVE_ORDER);
            case "hospitalId" -> Comparator.comparing(Room::getHospitalId, SortUtils.naturalIdComparator());
            case "id" -> Comparator.comparing(Room::getId, SortUtils.naturalIdComparator());
            default -> Comparator.comparing(Room::getNumber, SortUtils.naturalIdComparator());
        };
        if ("desc".equalsIgnoreCase(sortDir)) {
            comparator = comparator.reversed();
        }

        return roomRepository.findAll().stream()
                .filter(r -> number == null || number.isBlank() || (r.getNumber() != null && r.getNumber().toLowerCase().contains(number.trim().toLowerCase())))
                .filter(r -> status == null || status.isBlank() || (r.getStatus() != null && r.getStatus().name().equalsIgnoreCase(status.trim())))
                .filter(r -> hospitalId == null || hospitalId.isBlank() || hospitalId.trim().equals(r.getHospitalId()))
                .filter(r -> minCapacity == null || r.getCapacity() >= minCapacity)
                .sorted(comparator)
                .toList();
    }

    public void deleteRoom(String id) {
        Room room = roomRepository.findById(id);
        if (room != null && room.getStatus() == Room.RoomStatus.OCCUPIED) {
            throw new IllegalArgumentException("Eroare: Nu poti sterge o camera care este ocupata (OCCUPIED)!");
        }
        roomRepository.delete(id);
    }
}