package com.its.persona.controller;

import com.its.persona.dto.PersonaDTO;
import com.its.persona.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persone")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> getPersone(@RequestParam(required = false) Long id) {
        List<PersonaDTO> persone = personaService.getPersone(id);
        return ResponseEntity.ok(persone);
    }

    @PostMapping
    public ResponseEntity<PersonaDTO> saveOrUpdate(@RequestBody PersonaDTO dto) {
        PersonaDTO salvata = personaService.saveOrUpdate(dto);
        if (dto.getId() == null) {
            return new ResponseEntity<>(salvata, HttpStatus.CREATED);
        }
        return ResponseEntity.ok(salvata);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        personaService.delete(id);
    }
}