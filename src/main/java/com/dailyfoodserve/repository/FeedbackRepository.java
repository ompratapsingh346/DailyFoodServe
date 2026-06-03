package com.dailyfoodserve.repository;

import com.dailyfoodserve.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}