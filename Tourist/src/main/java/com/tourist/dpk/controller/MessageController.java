package com.tourist.dpk.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MessageController {

    @PostMapping("/print")
    public String printMessage(@RequestBody String message) {
        System.out.println("Received message: " + message);
        System.out.println("Processing completed for message: " + message);
        return "Message printed successfully!";
    }
}
