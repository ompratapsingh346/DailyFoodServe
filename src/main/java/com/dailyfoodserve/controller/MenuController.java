package com.dailyfoodserve.controller;

import com.dailyfoodserve.entity.Menu;
import com.dailyfoodserve.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuRepository menuRepository;

    // Add Menu
    @PostMapping
    public Menu addMenu(@RequestBody Menu menu) {
        return menuRepository.save(menu);
    }

    // Get All Menus
    @GetMapping
    public List<Menu> getAllMenus() {
        return menuRepository.findAll();
    }

    // Get Menu By ID
    @GetMapping("/{id}")
    public Menu getMenuById(@PathVariable Long id) {
        return menuRepository.findById(id).orElse(null);
    }

    // Delete Menu
    @DeleteMapping("/{id}")
    public String deleteMenu(@PathVariable Long id) {
        menuRepository.deleteById(id);
        return "Menu deleted successfully";
    }
}