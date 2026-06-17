package com.its.persona.service.ServiceImpl;

import com.its.persona.dto.PersonaDTO;
import com.its.persona.entity.Persona;
import com.its.persona.exception.ResourceNotFoundException;
import com.its.persona.repository.PersonaRepository;
import com.its.persona.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<PersonaDTO> getPersone(Long id) {
        List<PersonaDTO> result = new ArrayList<>();
        if (id != null) {
            Persona persona = personaRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Persona non trovata con ID: " + id));
            result.add(convertToDto(persona));
        } else {
            result = personaRepository.findAll().stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
        }
        return result;
    }

    @Override
    public PersonaDTO saveOrUpdate(PersonaDTO dto) {
        Persona persona;

        if (dto.getId() != null) {
            persona = personaRepository.findById(dto.getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Impossibile aggiornare. Persona inesistente con ID: " + dto.getId()));

            persona.setNome(dto.getNome());
            persona.setCognome(dto.getCognome());
            persona.setEta(dto.getEta());
            persona.setEmail(dto.getEmail());
            persona.setIndirizzo(dto.getIndirizzo());
        } else {
            persona = convertToEntity(dto);
        }

        Persona salvata = personaRepository.save(persona);
        return convertToDto(salvata);
    }

    @Override
    public void delete(Long id) {
        if (!personaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Impossibile eliminare. Persona inesistente con ID: " + id);
        }
        personaRepository.deleteById(id);
    }

    private PersonaDTO convertToDto(Persona entity) {
        PersonaDTO dto = new PersonaDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setCognome(entity.getCognome());
        dto.setEta(entity.getEta());
        dto.setEmail(entity.getEmail());
        dto.setIndirizzo(entity.getIndirizzo());
        return dto;
    }

    private Persona convertToEntity(PersonaDTO dto) {
        Persona entity = new Persona();
        entity.setNome(dto.getNome());
        entity.setCognome(dto.getCognome());
        entity.setEta(dto.getEta());
        entity.setEmail(dto.getEmail());
        entity.setIndirizzo(dto.getIndirizzo());
        return entity;
    }
}
