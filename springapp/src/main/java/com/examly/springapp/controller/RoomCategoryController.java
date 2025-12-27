package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService service;

    @PostMapping("/room-categories")
    public ResponseEntity<RoomCategory> add(@RequestBody RoomCategory r) {
        return new ResponseEntity<>(service.save(r), HttpStatus.CREATED);
    }

    @GetMapping("/room-categories")
    public ResponseEntity<List<RoomCategory>> getAll() {
        List<RoomCategory> list = service.findAll();
        return list.isEmpty()
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/room-categories/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Optional<RoomCategory> r = service.findById(id);
        return r.isPresent()
                ? new ResponseEntity<>(r.get(), HttpStatus.OK)
                : new ResponseEntity<>("Room category not found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/room-categories/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody RoomCategory r) {
        return service.update(id, r)
                .map(updated -> new ResponseEntity<>(updated, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/room-categories/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/room-categories/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> paginate(
            @PathVariable int page,
            @PathVariable int size) {

        return new ResponseEntity<>(service.paginate(page, size), HttpStatus.OK);
    }
}
