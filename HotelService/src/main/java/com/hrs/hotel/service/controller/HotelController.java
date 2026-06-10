package com.hrs.hotel.service.controller;

import com.hrs.hotel.service.entities.Hotel;
import com.hrs.hotel.service.services.impl.HotelServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    HotelServiceImpl hotelServices;

    HotelController(HotelServiceImpl hotelServices){
        this.hotelServices = hotelServices;
    }

    @PostMapping
    public ResponseEntity<Hotel> create(@RequestBody Hotel hotel) {
        String hotelId = UUID.randomUUID().toString();
        hotel.setHotelId(hotelId);
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelServices.create(hotel));
    }

    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        return ResponseEntity.ok(hotelServices.getAllHotels());
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getHotel(@PathVariable String hotelId) {
        return ResponseEntity.status(HttpStatus.OK).body(hotelServices.getHotel(hotelId));
    }

    @DeleteMapping("/{hotelId}")
    public void removeHotel(@PathVariable String hotelId) {
        hotelServices.removeHotel(hotelId);
    }

    @PutMapping("/{hotelId}") //update complete body - all data, if any field missing - data loss or null
    public ResponseEntity<Hotel> updateHotel(@PathVariable String hotelId, @RequestBody Hotel hotel){
        return ResponseEntity.ok(hotelServices.updateHotel(hotelId, hotel));
    }
}
