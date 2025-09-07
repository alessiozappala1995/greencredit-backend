package com.greencredit.dto;

import java.util.List;

import com.greencredit.model.Conto;

import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un Data Transfer Object (DTO) per un utente.
 * Viene utilizzata per trasferire i dati dell'utente ( anagrafica e dati relativi al conto ) tra i vari strati
 * dell'applicazione senza esporre direttamente la logica di business.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
public class UtenteDto {

	private long id;
	private String nome;
	private String cognome;
	private String anno;
	private String codiceFiscale;
	private String email;
	private String telefono;
	private long codiceUtente;
	private List<Conto> conti;
	
	public UtenteDto() {}
}
