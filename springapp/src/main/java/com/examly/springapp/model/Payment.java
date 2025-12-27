package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity

@Table
public class Payment {
    @Id
    private int paymentId;

    @Column
    private int amount;

    @Column
    private String paymentMethod;

    @Column
    private int bookingId;
}
