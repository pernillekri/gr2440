
package com.example.planttracker.controller;

import com.example.planttracker.model.Profile;
import com.example.planttracker.service.PlantTrackerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/planttracker/api")
public class PlantTrackerController {
  
    @Autowired
      private PlantTrackerService plantTrackerService;

    // Register a new user
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Profile profile) {
        boolean success = plantTrackerService.registerProfile(profile);
        if (success) {
            return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Username already exists", HttpStatus.CONFLICT);
        }
    }

    // Log in a user
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username, @RequestParam String password) {
        boolean success = plantTrackerService.login(username, password);
        if (success) {
            return new ResponseEntity<>("Login successful", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
        }
    }


}
