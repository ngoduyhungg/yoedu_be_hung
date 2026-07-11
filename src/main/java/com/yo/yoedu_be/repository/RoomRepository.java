package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Integer> {
    boolean existsByRoomCode(String roomCode);
}
