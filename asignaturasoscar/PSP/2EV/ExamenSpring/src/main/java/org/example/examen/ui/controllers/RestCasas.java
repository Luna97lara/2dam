package org.example.examen.ui.controllers;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.examen.domain.modelo.Casa;
import org.example.examen.domain.services.CasaService;
import org.example.examen.ui.interceptor.RequiresAuth;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/casas")
public class RestCasas {

    private final CasaService casaService;

    public RestCasas(CasaService casaService) {
        this.casaService = casaService;
    }

    @GetMapping
    public List<Casa> findAll(){
        return casaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Casa> findById(@PathVariable long id, HttpSession session){
        if(casaService.findById(id).isPresent()){
            return new ResponseEntity<>(casaService.findById(id).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @RequiresAuth
    @PostMapping("/addcasa")
    @ResponseStatus(HttpStatus.CREATED)
    public Casa add(@RequestBody Casa casa, HttpSession session){
        return casaService.save(casa);
    }

    @RequiresAuth
    @PutMapping("/updatecasa")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Casa> update(@RequestParam long id, @RequestBody Casa casa, HttpSession session){
        return casaService.update(id, casa)
                .map(updated -> new ResponseEntity<>(
                        updated, HttpStatus.OK
                )).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @RequiresAuth
    @DeleteMapping("/deletecasa")
    public void delete(@RequestParam long id, HttpSession session){
        casaService.delete(id);
    }


}
