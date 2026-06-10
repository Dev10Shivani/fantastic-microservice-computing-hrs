package com.hrs.hotel.service.services.impl;

import com.hrs.hotel.service.entities.Hotel;
import com.hrs.hotel.service.exceptions.ResouceNotFoundException;
import com.hrs.hotel.service.repository.HotelRepository;
import com.hrs.hotel.service.services.HotelServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelServices {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getHotel(String hotelId) {
        return hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResouceNotFoundException("Hotel with given id not found !! : "+hotelId));
    }

    @Override
    public void removeHotel(String hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId)
                        .orElseThrow(()-> new ResouceNotFoundException("Hotel with given id not found !! :" +hotelId));
        hotelRepository.delete(hotel);
    }

    @Override
    public Hotel updateHotel(String hotelId, Hotel hotel) {
        Hotel hotelDetail = hotelRepository.findById(hotelId)
                .orElseThrow(()-> new ResouceNotFoundException("Hotel with given id not found !! :" +hotelId));

        hotelDetail.setName(hotel.getName());
        hotelDetail.setLocation(hotel.getLocation());
        hotelDetail.setAbout(hotel.getAbout());

        return hotelRepository.save(hotelDetail);
    }


}
