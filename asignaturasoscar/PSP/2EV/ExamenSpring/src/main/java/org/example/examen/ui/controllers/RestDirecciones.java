package org.example.examen.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.examen.domain.modelo.Direccion;
import org.example.examen.domain.services.DireccionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/direcciones")
public class RestDirecciones {

    private final DireccionService direccionService;


    public RestDirecciones(DireccionService direccionService) {
        this.direccionService = direccionService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Direccion> getDirecciones(@PathVariable long id, HttpSession session){
        if(direccionService.findById(id).isPresent()){
            return new ResponseEntity<>(direccionService.findById(id).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
