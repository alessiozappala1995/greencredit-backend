package com.greencredit.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un'entità Utente, che viene mappata alla tabella
 * "utente" nel database. Ogni oggetto di questa classe rappresenta un Utente
 * con le relativa anagrafica e le informazioni del conto.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Entity
@Table(name = "utente")
@Getter
@Setter
public class Utente {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "utente_id", nullable = false)
	private long id;
	@Column(name = "utente_nome", nullable = false)
	private String nome;
	@Column(name = "utente_cognome", nullable = false)
	private String cognome;
	@Column(name = "utente_anno", nullable = false)
	@JsonFormat(pattern = "yyyy-MM-dd")
	private String anno;
	@Column(name = "utente_codice_fiscale", nullable = false)
	private String codiceFiscale;
	@Column(name = "utente_email", nullable = false)
	private String email;
	@Column(name = "utente_telefono", nullable = false)
	private String telefono;
	@Column(name = "utente_codice", nullable = false)
	private long codiceUtente;
	@ManyToMany(mappedBy = "utenti")
	private List<Conto> contiBancari;

	public Utente() {
		// TODO Auto-generated constructor stub
	}

}
