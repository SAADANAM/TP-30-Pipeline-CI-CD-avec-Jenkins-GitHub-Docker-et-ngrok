package com.example.Point.of.sale.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Controller handling HTTP requests for the main page
@RestController
@RequestMapping("/")
public class HelloController {

    // Returns a greeting message
    @GetMapping
    public String hello() {
        return "Hello from new test :)";
    }

    // Retrieves user information
    @GetMapping("/user")
    public String getUsers() {
        return "Users";
    }

    // Retrieves the presentation content
    @GetMapping("/presentation")
    public String getPresentation() {
        return "presentation";
    }
}
