package com.example.hospital.repository.memory;

import com.example.hospital.model.Room;
import com.example.hospital.repository.RoomRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("memory")
public class MemoryRoomRepository extends InMemoryRepository<Room> implements RoomRepository {
}