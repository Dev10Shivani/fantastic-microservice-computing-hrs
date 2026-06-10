package com.hrs.hotel.service.repository;

import com.hrs.hotel.service.entities.Hotel;import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, String> {
}
