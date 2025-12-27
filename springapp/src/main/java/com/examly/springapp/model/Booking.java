package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity

@Table
public class Booking {
    @Id
    private int bookingId;

    @Id
    private int roomId;

    @Id
    private int guestId;

    @Column
    private String checkInDate;
    
    @Column
    private String checkOutDate;
}
