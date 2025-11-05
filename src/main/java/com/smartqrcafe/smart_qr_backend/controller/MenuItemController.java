package com.smartqrcafe.smart_qr_backend.controller;
import com.smartqrcafe.smart_qr_backend.repository.MenuItemRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.smartqrcafe.smart_qr_backend.model.MenuItem;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*")  // allows frontend to call this API
public class MenuItemController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    // Get all items
    @GetMapping
    public List<MenuItem> getAllItems() {
        return menuItemRepository.findAll();
    }

    // Add a new item
    @PostMapping
    public MenuItem addItem(@RequestBody MenuItem item) {
        return menuItemRepository.save(item);
    }
}
