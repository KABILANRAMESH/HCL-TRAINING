package com.example.assignment7.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/public/hello")
    public String publicHello() {
        return "Welcome! This is a public endpoint.";
    }

    @GetMapping("/api/student/profile")
    public String studentProfile() {
        return "Welcome Student! You can access your profile.";
    }

    @GetMapping("/api/admin/dashboard")
    public String adminDashboard() {
        return "Welcome Admin! You can access the dashboard.";
    }
}