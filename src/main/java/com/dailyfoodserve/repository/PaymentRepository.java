package com.dailyfoodserve.repository;

import com.dailyfoodserve.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}