package com.greencredit.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un Data Transfer Object (DTO) per la classe Carta.
 * Viene utilizzata per gestire i dati inerenti ad una carta
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
public class CartaDto {
	
	private Long id;
	private String numeroCarta;
	private LocalDate scadenza;
	private String tipo;
	private boolean attiva;

	public CartaDto() {}
}
