package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/")        // обязательно добавить слеш!
    public String status() {
        return "server is running";
    }

    @GetMapping("/ping")    // обязательно добавить слеш!
    public String ping() {
        return "pong";
    }
}