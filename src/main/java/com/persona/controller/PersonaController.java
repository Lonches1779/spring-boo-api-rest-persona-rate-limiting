package com.persona.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

@RestController
@RequestMapping({"personas"})
public class PersonaController {
	@Autowired
	private IPersonaService service;
	
	@GetMapping("listar")
	public List<Persona> listAllPersona(){
		List<Persona> personas= (List<Persona>) service.listPersonas();
		return personas;
	}
}
