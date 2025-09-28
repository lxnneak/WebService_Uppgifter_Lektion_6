package com.example.WebService_Uppgifter_Lektion_6.controller;

import com.example.WebService_Uppgifter_Lektion_6.model.CustomUser;
import com.example.WebService_Uppgifter_Lektion_6.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class UserController {

    @Autowired
    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<CustomUser> registerUser(@RequestBody CustomUser user) {
        return ResponseEntity.ok(userRepository.save(user));
    }

    @GetMapping("/getallusers")
    public ResponseEntity<List<CustomUser>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    @DeleteMapping("/deleteuser/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable long id) {
        if (userRepository.findById(id).isPresent()) {
            userRepository.deleteById(id);
            return ResponseEntity.status(200).build();
        } else {
            return ResponseEntity.status(404).build();
        }


    }

}