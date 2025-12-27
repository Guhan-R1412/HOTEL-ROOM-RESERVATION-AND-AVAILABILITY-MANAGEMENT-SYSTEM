package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping
    public ResponseEntity<Room> add(@RequestBody Room r) {
        return new ResponseEntity<>(service.save(r), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Room>> getAll() {
        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        return service.findById(id)
                .map(r -> new ResponseEntity<>(r, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody Room r) {
        return service.update(id, r)
                .map(updated -> new ResponseEntity<>(updated, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<List<Room>> byCategory(@PathVariable String name) {
        return new ResponseEntity<>(service.getByCategory(name), HttpStatus.OK);
    }

    @GetMapping("/number/{num}")
    public ResponseEntity<?> byNumber(@PathVariable String num) {
        List<Room> list = service.getByNumber(num);
        return list.isEmpty()
                ? new ResponseEntity<>("No room found with number: " + num, HttpStatus.NOT_FOUND)
                : new ResponseEntity<>(list, HttpStatus.OK);
    }
}
