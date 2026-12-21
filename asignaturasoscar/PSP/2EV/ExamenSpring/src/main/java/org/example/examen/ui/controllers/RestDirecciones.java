package org.example.examen.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.examen.domain.modelo.Direccion;
import org.example.examen.domain.services.DireccionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/direcciones")
public class RestDirecciones {

    private final DireccionService direccionService;


    public RestDirecciones(DireccionService direccionService) {
        this.direccionService = direccionService;
    }

    @GetMapping("{id}")
    public ResponseEntity<Direccion> getDirecciones(@RequestParam long id, HttpSession session){
        if(direccionService.findById(id).isPresent()){
            return new ResponseEntity<>(direccionService.findById(id).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
