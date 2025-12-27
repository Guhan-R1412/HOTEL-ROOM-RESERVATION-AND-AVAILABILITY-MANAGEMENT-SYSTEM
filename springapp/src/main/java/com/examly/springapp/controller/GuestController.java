package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    @Autowired
    private GuestRepo repo;

    @PostMapping
    public ResponseEntity<Guest> add(@RequestBody Guest g) {
        return new ResponseEntity<>(repo.save(g), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Guest>> getAll() {
        return new ResponseEntity<>(repo.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        return repo.findById(id)
                .map(g -> new ResponseEntity<>(g, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody Guest g) {
        return repo.findById(id).map(existing -> {
            existing.setName(g.getName());
            existing.setPhone(g.getPhone());
            existing.setEmail(g.getEmail());
            return new ResponseEntity<>(repo.save(existing), HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> byPhone(@PathVariable String phone) {
        List<Guest> list = repo.findByPhone(phone);
        return list.isEmpty()
                ? new ResponseEntity<>("No guest found with phone: " + phone, HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> byEmail(@PathVariable String email) {
        return new ResponseEntity<>(repo.findByEmail(email), HttpStatus.OK);
    }
}
