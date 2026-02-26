package com.esieeit.projetsi.api.controller;

import com.esieeit.projetsi.api.dto.UserLoginRequest;
import com.esieeit.projetsi.api.dto.UserRegisterRequest;
import com.esieeit.projetsi.application.service.UserService;
import com.esieeit.projetsi.domain.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserRegisterRequest request) {
        User user = new User(request.getEmail(), request.getPseudo(), "HASHED_PWD_TODO");
        User savedUser = userService.registerUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserLoginRequest request) {
        // TODO: Implement actual authentication mechanism
        return ResponseEntity.ok("DUMMY_JWT_TOKEN");
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
