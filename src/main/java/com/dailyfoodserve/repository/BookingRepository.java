package com.dailyfoodserve.repository;

import com.dailyfoodserve.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}