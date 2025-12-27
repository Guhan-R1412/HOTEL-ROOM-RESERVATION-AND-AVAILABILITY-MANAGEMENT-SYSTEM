package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Booking;

@RestController

@RequestMapping("/bookingController")
public class BookingController
{
    @GetMapping("/booking/{id}")
    public ResponseEntity<Booking> findOne(@PathVariable int id)
    {
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
