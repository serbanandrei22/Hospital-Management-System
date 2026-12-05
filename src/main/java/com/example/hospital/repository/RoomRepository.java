package com.example.hospital.repository;

import com.example.hospital.model.Room;
import com.example.hospital.repository.file.InFileRepository;
import org.springframework.stereotype.Repository;

@Repository
public class RoomRepository extends InFileRepository<Room> {

    public RoomRepository() {
        super("src/main/resources/data/Room.json", Room.class);
    }
}
