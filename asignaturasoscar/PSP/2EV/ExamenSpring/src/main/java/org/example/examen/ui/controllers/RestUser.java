package org.example.examen.ui.controllers;


import jakarta.servlet.http.HttpSession;
import org.example.examen.domain.modelo.Usuario;
import org.example.examen.domain.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class RestUser {

    private final UserService userService;

    public RestUser(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<Usuario> getAll(){
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> findById(@PathVariable long id, HttpSession session){
        if(userService.findById(id).isPresent()){
            return new ResponseEntity<>(userService.findById(id).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

