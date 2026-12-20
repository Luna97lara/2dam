package org.example.mispringcito.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.bouncycastle.util.encoders.Base64;
import org.example.mispringcito.domain.model.User;
import org.example.mispringcito.domain.services.EmailService;
import org.example.mispringcito.domain.services.UserService;
import org.example.mispringcito.ui.dto.LoginDTO;
import org.example.mispringcito.ui.dto.RegisterDTO;
import org.hibernate.mapping.UnionSubclass;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder, EmailService emailService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginDTO loginDTO, HttpSession session){
        Optional<User> user = userService.login(loginDTO.username(), loginDTO.password(), session);
        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.UNAUTHORIZED));
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterDTO registerDTO){
        if(userService.existsByName(registerDTO.username())){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        String hashedPassword = passwordEncoder.encode(registerDTO.password());

        SecureRandom random = new SecureRandom();
        byte[] secure = new byte[16];
        random.nextBytes(secure);
        String activatedCode = new String(Base64.encode(secure));

        User newUser = new User(null,
                registerDTO.username(),
                hashedPassword,
                registerDTO.email(),
                registerDTO.nombre(),
                false,
                activatedCode);

        emailService.sendActivationEmail(newUser.email(), newUser.name(), newUser.activateCode());

        User savedUser = userService.save(newUser);

        return new ResponseEntity<>(savedUser, HttpStatus.OK);

    }

}
