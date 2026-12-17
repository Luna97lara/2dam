package org.example.mispringcito.ui.controllers;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/hash")
public class PasswordHashController {

    private final BCryptPasswordEncoder bCryptencoder=new BCryptPasswordEncoder();
    private final Pbkdf2PasswordEncoder pbkdf2encoder= Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    private final Argon2PasswordEncoder argonencoder=Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();



    @GetMapping
    public String hash(
            @RequestParam(required = false) String password,
            @RequestParam(defaultValue = "bcrypt") String algorithm,
            Model model) throws ClassNotFoundException {
        if (password != null && !password.isEmpty()) {
            String hash;
            String currentAlgorithm;

            switch (algorithm.toLowerCase()) {
                case "pbkf2":
                    hash = pbkdf2encoder.encode(password);
                    currentAlgorithm = "PBKDF2";
                    break;
                case "argon2":
                    hash = argonencoder.encode(password);
                    currentAlgorithm = "Argon2";
                    break;
                case "bcrypt":
                    hash = bCryptencoder.encode(password);
                    currentAlgorithm = "BCrypt";
                    break;
                default:
                    hash = argonencoder.encode(password);
                    currentAlgorithm = "Argon2";
                    break;
            }

            model.addAttribute("password", password);
            model.addAttribute("hash", hash);
            model.addAttribute("algorithm", currentAlgorithm);
            model.addAttribute("hashLength", hash.length());

        }

        return "password-hash";

    }

}
