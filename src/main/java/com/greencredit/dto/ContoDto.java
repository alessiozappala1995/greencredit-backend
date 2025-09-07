package com.greencredit.dto;

import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un Data Transfer Object (DTO) per un conto.
 * Viene utilizzata per trasferire i dati del conto tra i vari strati
 * dell'applicazione senza esporre direttamente la logica di business.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
public class ContoDto {

	private long id;
	private String numero;
	private String tipo;
	private String iban;
	private double saldo;
	private Date data;
	private boolean attivo;
    private List<UtenteDto> utenti;
    private List<NotificaDto> notificheId;
    private List<TransazioneDto> transazioneId;
	
	public ContoDto() {}
}
