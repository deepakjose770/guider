package com.tourist.dpk.controller;

import com.tourist.dpk.dto.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MessageController {

    @PostMapping(value = "/print",
            consumes = "application/json",
            produces = "application/json")
    @ResponseBody
    public ResponseEntity<User> printMessage(@RequestBody User user) {
        // Print the received user to the console
        System.out.println("Received user: " + user);

        // Process the user object
        // For now, just return the user object
        System.out.println("Processing completed for user: " + user);

        return new ResponseEntity<>(user, HttpStatus.OK);
    }
}
