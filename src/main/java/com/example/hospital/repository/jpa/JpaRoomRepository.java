package com.example.hospital.repository.jpa;

import com.example.hospital.model.Room;
import com.example.hospital.repository.RoomRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

interface SpringDataRoomJpa extends JpaRepository<Room, String> {}

@Repository
@Profile("mysql")
public class JpaRoomRepository extends JpaBaseRepository<Room> implements RoomRepository {
    public JpaRoomRepository(SpringDataRoomJpa jpaRepository) {
        super(jpaRepository);
    }
}