package com.javaMonk.hotelBooking.dto;

import com.javaMonk.hotelBooking.model.Hotel;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

public class RoomDto {

    private Long id;
    private Hotel hotel;
    private String type;
    private BigDecimal basePrice;
    private Integer totalCount;
    private Integer capacity;
    private String[] photos;
    private String[] amenities;

}
