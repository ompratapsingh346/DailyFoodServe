package com.dailyfoodserve.controller;

import com.dailyfoodserve.entity.Booking;
import com.dailyfoodserve.entity.Feedback;
import com.dailyfoodserve.entity.Payment;
import com.dailyfoodserve.entity.User;
import com.dailyfoodserve.repository.BookingRepository;
import com.dailyfoodserve.repository.FeedbackRepository;
import com.dailyfoodserve.repository.PaymentRepository;
import com.dailyfoodserve.repository.UserRepository;
import com.dailyfoodserve.dto.StatsResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return bookingRepository.findAll();
    }

    @GetMapping("/payments")
    public List<Payment> getPayments() {
        return paymentRepository.findAll();
    }

    @GetMapping("/feedbacks")
    public List<Feedback> getFeedbacks() {
        return feedbackRepository.findAll();
    }

    @GetMapping("/stats")
public StatsResponse getStats() {

    StatsResponse stats = new StatsResponse();

    stats.setTotalUsers(userRepository.count());
    stats.setTotalBookings(bookingRepository.count());
    stats.setTotalPayments(paymentRepository.count());
    stats.setTotalFeedbacks(feedbackRepository.count());

    return stats;
}
}