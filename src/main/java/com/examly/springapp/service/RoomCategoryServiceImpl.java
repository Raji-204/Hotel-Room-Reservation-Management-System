package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {
    @Autowired
    private RoomCategoryRepo roomCategoryRepo;

    @Override
    public RoomCategory saveRoomCategory(RoomCategory roomCategory) {
        return roomCategoryRepo.save(roomCategory);
    }

    @Override
    public List<RoomCategory> getAllRoomCategories() {
        return roomCategoryRepo.findAll();
    }

    @Override
    public RoomCategory getRoomCategoryById(Long id) {
        return roomCategoryRepo.findById(id).orElse(null);
    }

    @Override
    public RoomCategory updateRoomCategory(Long id, RoomCategory roomCategory) {
        if (roomCategoryRepo.existsById(id)) {
            roomCategory.setCategoryId(id);
            return roomCategoryRepo.save(roomCategory);
        }
        return null;
    }

    @Override
    public void deleteRoomCategory(Long id) {
        roomCategoryRepo.deleteById(id);
    }

    @Override
    public Page<RoomCategory> getRoomCategoriesWithPagination(int page, int size) {
        return roomCategoryRepo.findAll(PageRequest.of(page, size));
    }
}