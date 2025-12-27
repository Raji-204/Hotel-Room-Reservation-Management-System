package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {
    @Autowired
    private RoomCategoryService roomCategoryService;

    @PostMapping
    public ResponseEntity<?> createRoomCategory(@RequestBody RoomCategory roomCategory) {
        if (roomCategory == null || roomCategory.getCategoryName() == null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory saved = roomCategoryService.saveRoomCategory(roomCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<?> getAllRoomCategories() {
        List<RoomCategory> categories = roomCategoryService.getAllRoomCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoomCategoryById(@PathVariable Long id) {
        RoomCategory category = roomCategoryService.getRoomCategoryById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Room category not found");
        }
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateRoomCategory(@PathVariable Long id, @RequestBody RoomCategory roomCategory) {
        RoomCategory updated = roomCategoryService.updateRoomCategory(id, roomCategory);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoomCategory(@PathVariable Long id) {
        roomCategoryService.deleteRoomCategory(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getRoomCategoriesWithPagination(@PathVariable int page, @PathVariable int size) {
        Page<RoomCategory> categories = roomCategoryService.getRoomCategoriesWithPagination(page, size);
        return ResponseEntity.ok(categories);
    }
}