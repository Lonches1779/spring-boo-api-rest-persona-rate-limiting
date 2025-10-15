package com.persona.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.persona.modelo.Persona;
import com.persona.repository.PersonaRepository;
@Service
public class PersonaServiceImpl  implements IPersonaService{
	@Autowired
	private PersonaRepository repository;
	

	@Override
	public List<Persona> listPersonas() {
		
		return (List<Persona>) repository.findAll();
	}

}
