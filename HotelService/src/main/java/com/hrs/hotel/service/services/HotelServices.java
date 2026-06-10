package com.hrs.hotel.service.services;

import com.hrs.hotel.service.entities.Hotel;

import java.util.List;

public interface HotelServices {
    //create
    Hotel create(Hotel hotel);

    //get all
    List<Hotel> getAllHotels();

    //get single
    Hotel getHotel(String hotelId);

    //delete
    void removeHotel(String hotelId);

    //update
    Hotel updateHotel(String hotelId, Hotel hotel);

}
