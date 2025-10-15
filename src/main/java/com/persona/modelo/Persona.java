package com.persona.modelo;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PERSONA")
@NoArgsConstructor  //CONSTRUCTOR  VACIO
@AllArgsConstructor  //CONSTRUCTOR CON LOS PARAMETROS
@Data
public class Persona {
	@Id
	@Column(name = "ID")
	@GeneratedValue
	private int id;
	@Column(name = "NOMBRE")
	private String nombre;
	@Column(name = "telefono")
	private String telefono;

}
