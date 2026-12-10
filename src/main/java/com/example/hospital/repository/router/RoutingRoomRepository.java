package com.example.hospital.repository.router;

import com.example.hospital.config.StorageContext;
import com.example.hospital.model.Room;
import com.example.hospital.repository.RoomRepository;
import com.example.hospital.repository.file.FileRoomRepository;
import com.example.hospital.repository.jpa.JpaRoomRepository;
import com.example.hospital.repository.memory.MemoryRoomRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class RoutingRoomRepository implements RoomRepository {
    private final StorageContext storageContext;
    private final MemoryRoomRepository memoryRepo;
    private final FileRoomRepository fileRepo;
    private final JpaRoomRepository jpaRepo;

    public RoutingRoomRepository(StorageContext storageContext,
                                 MemoryRoomRepository memoryRepo,
                                 FileRoomRepository fileRepo,
                                 JpaRoomRepository jpaRepo) {
        this.storageContext = storageContext;
        this.memoryRepo = memoryRepo;
        this.fileRepo = fileRepo;
        this.jpaRepo = jpaRepo;
    }

    private RoomRepository current() {
        return switch (storageContext.getCurrentMode()) {
            case "memory" -> memoryRepo;
            case "mysql" -> jpaRepo;
            default -> fileRepo;
        };
    }

    @Override public void save(Room object) { current().save(object); }
    @Override public List<Room> findAll() { return current().findAll(); }
    @Override public Room findById(String id) { return current().findById(id); }
    @Override public void delete(String id) { current().delete(id); }
}