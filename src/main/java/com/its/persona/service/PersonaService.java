package com.its.persona.service;
import com.its.persona.dto.PersonaDTO;
import java.util.List;

public interface PersonaService {
    List<PersonaDTO> getPersone(Long id);
    PersonaDTO saveOrUpdate(PersonaDTO dto);
    void delete(Long id);
}