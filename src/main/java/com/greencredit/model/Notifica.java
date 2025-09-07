package com.greencredit.model;

import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un'entità Notifica, che viene mappata alla tabella
 * "notifica" nel database. Ogni oggetto di questa classe rappresenta una notifica,
 * emessa dalla banca, con le relative informazioni.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
@Entity(name = "notifica")
public class Notifica {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "notifica_id", nullable = false)
	private Long id;
	@Column(name = "notifica_messaggio", nullable = false)
	private String messaggio;
	@Column(name = "notifica_data", nullable = false)
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime notificationDate;
	@Column(name = "notifica_attiva", nullable = false)
	private boolean attiva;
	@Column(name = "conto_id", nullable = false)
	 private long contoAssociato;
	
	public Notifica() {}
}
