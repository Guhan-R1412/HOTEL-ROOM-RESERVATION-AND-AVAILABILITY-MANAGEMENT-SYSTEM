package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomService {

    @Autowired
    private RoomRepo repo;

    public Room save(Room r) {
        return repo.save(r);
    }

    public List<Room> findAll() {
        return repo.findAll();
    }

    public Optional<Room> findById(int id) {
        return repo.findById(id);
    }

    public Optional<Room> update(int id, Room r) {
        return repo.findById(id).map(existing -> {
            existing.setRoomNumber(r.getRoomNumber());
            existing.setPricePerNight(r.getPricePerNight());
            existing.setAvailable(r.isAvailable());
            existing.setRoomCategory(r.getRoomCategory());
            return repo.save(existing);
        });
    }

    public List<Room> getByCategory(String name) {
        return repo.findByRoomCategory_CategoryName(name);
    }

    public List<Room> getByNumber(String number) {
        return repo.findByRoomNumber(number);
    }
}
