package com.dailyfoodserve.repository;

import com.dailyfoodserve.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu, Long> {
}