package com.greencredit.model;

import java.time.LocalDate;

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
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un'entità Carta, che viene mappata alla tabella
 * "carta" nel database. Ogni oggetto di questa classe rappresenta una carta
 * bancaria con le relative informazioni, come il numero, la data di scadenza,
 * il tipo e lo stato di attivazione.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
@Entity
@Table(name = "carta")
public class Carta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "carta_id")
	private Long id;
	@Column(name = "carta_numero")
	@NotNull
	private String numeroCarta;
	@Column(name = "carta_scadenza")
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDate scadenza;
	@Column(name = "carta_tipo")
	private String tipo;
	@Column(name = "carta_attiva")
	private boolean attiva;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "conto_id", nullable = false)
	private Conto contoAssociato;

	public Carta() {}
}
