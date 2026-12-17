package com.javaMonk.hotelBooking.service;

import com.javaMonk.hotelBooking.dto.HotelDto;
import com.javaMonk.hotelBooking.model.Hotel;
import com.javaMonk.hotelBooking.repositories.HotelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("inside createNewHotel by name{}", hotelDto.getName());
        Hotel hotel = modelMapper.map(hotelDto, Hotel.class);
        log.info("inside createNewHotel hotel created by id{}", hotel.getId());
        hotel =hotelRepository.save(hotel);
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public Hotel getHotelById(Long id) {
        log.info("inside getHotelById id{}", id);
       return hotelRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("No hotel found by id "+id));
    }
}
