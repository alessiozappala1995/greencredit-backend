package com.greencredit.dto;

import java.time.LocalDateTime;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un Data Transfer Object (DTO) per una transazione.
 * Viene utilizzata per trasferire i dati di una transazione tra i vari strati
 * dell'applicazione senza esporre direttamente la logica di business.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
public class TransazioneDto {
	
	private long id;
	private double importo;
	private LocalDateTime data;
	private String tipo;
	private String descrizione;
	private String stato;
	private long contoAssociatoId;
	private String iban;
	
	public TransazioneDto() {}
}
