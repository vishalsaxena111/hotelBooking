package com.javaMonk.hotelBooking.controller;

import com.javaMonk.hotelBooking.dto.HotelDto;
import com.javaMonk.hotelBooking.model.Hotel;
import com.javaMonk.hotelBooking.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @PostMapping()
    public ResponseEntity<HotelDto> createNewHotel(@RequestBody HotelDto hotelDto){
       HotelDto dto =  hotelService.createNewHotel(hotelDto);
       return new ResponseEntity<>(dto, HttpStatus.CREATED);

    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable Long hotelId){
        return ResponseEntity.ok(hotelService.getHotelById(hotelId));
    }

}
