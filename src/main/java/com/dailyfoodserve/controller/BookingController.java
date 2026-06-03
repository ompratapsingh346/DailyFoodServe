package com.dailyfoodserve.controller;

import com.dailyfoodserve.entity.Booking;
import com.dailyfoodserve.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingRepository.save(booking);
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @DeleteMapping("/{id}")
public String cancelBooking(@PathVariable Long id) {

    bookingRepository.deleteById(id);

    return "Booking Cancelled Successfully";
}
}