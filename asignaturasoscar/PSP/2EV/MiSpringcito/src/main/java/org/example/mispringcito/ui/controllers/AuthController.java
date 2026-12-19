package org.example.mispringcito.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.mispringcito.domain.model.User;
import org.example.mispringcito.domain.services.UserService;
import org.example.mispringcito.ui.dto.LoginDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;


    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO, HttpSession session){
        Optional<User> user = userService.login(loginDTO.username(), loginDTO.password(), session);
        if (user.isPresent()) {

        }
    }

}
