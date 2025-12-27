package com.examly.springapp.repository;

import com.examly.springapp.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RoomRepo extends JpaRepository<Room, Long> {
    @Query("SELECT r FROM Room r WHERE r.roomCategory.categoryName = ?1")
    List<Room> findByRoomCategoryCategoryName(String categoryName);
    
    List<Room> findByRoomNumber(String roomNumber);
}