package com.example.hospital.repository.file;

import com.example.hospital.model.Room;
import com.example.hospital.repository.RoomRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("file")
public class FileRoomRepository extends InFileRepository<Room> implements RoomRepository {
    public FileRoomRepository() {
        super("src/main/resources/data/Room.json", Room.class);
    }
}