package com.javaMonk.hotelBooking.model;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class HotelContactInfo {
    private String address;
    private String phoneNumber;
    private String email;
    private String location;
}
