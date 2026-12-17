package com.javaMonk.hotelBooking.service;

import com.javaMonk.hotelBooking.dto.HotelDto;
import com.javaMonk.hotelBooking.model.Hotel;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotelDto);

    Hotel getHotelById(Long id);

}
