package com.greencredit.model;



import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un'entità Transazione, che viene mappata alla tabella
 * "transazione" nel database. Ogni oggetto di questa classe rappresenta una Transazione
 * bancaria con le relative informazioni.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
@Entity
@Table(name = "transazione")
public class Transazione {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "transazione_id", nullable = false)
	private long id;
	@Column(name = "transazione_importo", nullable = false)
	private double importo;
	@Column(name = "transazione_data", nullable = false)
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime data;
	@Column(name = "transazione_tipo", nullable = false)
	private String tipo;
	@Column(name = "transazione_descrizione", nullable = false)
	private String descrizione;
	@Column(name = "transazione_stato", nullable = false)
	private String stato;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "conto_id", nullable = false)
	private Conto contoAssociato;

	public Transazione() {
		// TODO Auto-generated constructor stub
	}
}
