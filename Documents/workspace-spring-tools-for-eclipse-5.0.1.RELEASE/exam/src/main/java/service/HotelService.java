package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public Hotel addHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            throw new IllegalArgumentException("Hotel ID must be provided and not null");
        }
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            throw new IllegalArgumentException("Hotel ID must be provided and not null");
        }
        if (!hotelRepository.existsById(hotel.getHotelId())) {
            throw new IllegalArgumentException("Hotel with ID " + hotel.getHotelId() + " does not exist");
        }
        return hotelRepository.save(hotel);
    }
}