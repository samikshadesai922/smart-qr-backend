package com.smartqrcafe.smart_qr_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "✅ Smart QR Café Backend is running successfully!";
    }
}
