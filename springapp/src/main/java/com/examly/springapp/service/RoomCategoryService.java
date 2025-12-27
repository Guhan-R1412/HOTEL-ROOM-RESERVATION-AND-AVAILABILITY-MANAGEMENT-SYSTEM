package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryService {

    @Autowired
    private RoomCategoryRepo repo;

    public RoomCategory save(RoomCategory r) {
        return repo.save(r);
    }

    public List<RoomCategory> findAll() {
        return repo.findAll();
    }

    public Optional<RoomCategory> findById(int id) {
        return repo.findById(id);
    }

    public Optional<RoomCategory> update(int id, RoomCategory r) {
        return repo.findById(id).map(existing -> {
            existing.setCategoryName(r.getCategoryName());
            return repo.save(existing);
        });
    }

    public Page<RoomCategory> paginate(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("categoryId"));
        return repo.findAll(pageable);
    }
}
