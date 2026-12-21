package org.example.examen.ui.controllers;

import org.example.examen.domain.modelo.Usuario;
import org.example.examen.domain.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
@RequestMapping("/auth")
public class ActivationController {
    private final UserService userService;



    public ActivationController(UserService userService) {
        this.userService = userService;

    }

    @GetMapping("/activate")
    public String activate(@RequestParam String code, Model model) {
        Optional<Usuario> optional = userService.findByActivateCode(code);
        if (optional.isEmpty()) {
            model.addAttribute("error","inexistent activation code");
            return "error";
        }
        Usuario user = optional.get().withActivado(true);

        userService.save(user);

        model.addAttribute("code", "activated user");
        return "activation";
    }
}
