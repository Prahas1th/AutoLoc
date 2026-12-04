package com.example.autoloc_api.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "AutoLoc API is running!";
    }

    @GetMapping("/api/status")
    public String status() {
        return "OK";
    }
}