package com.greencredit.model;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un'entità Conto, che viene mappata alla tabella
 * "conto" nel database. Ogni oggetto di questa classe rappresenta un conto bancario
 * con le relative informazioni.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Entity
@Table(name = "conto")
@Getter
@Setter
public class Conto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "conto_id", nullable = false)
	private long id;
	@Column(name = "conto_numero" , nullable = false)
	private String numero;
	@Column(name = "conto_tipo", nullable = false)
	private String tipo;
	@Column(name = "conto_iban", nullable = false)
	private String iban;
	@Column(name = "conto_saldo", nullable = false)
	private double saldo;
	@Column(name = "conto_data", nullable = false)
	private Date data;
	@Column(name = "conto_attivo", nullable = false)
	private boolean attivo;
	
	@ManyToMany
    @JoinTable(
        name = "conto_utente", 
        joinColumns = @JoinColumn(name = "conto_id"), 
        inverseJoinColumns = @JoinColumn(name = "utente_id")
    )
    private List<Utente> utenti;
	
	@OneToMany(mappedBy = "contoAssociato", fetch = FetchType.LAZY)
    private List<Notifica> notifiche;
	
	@OneToMany(mappedBy = "contoAssociato", fetch = FetchType.LAZY)
    private List<Transazione> transazione;

	public Conto() {}
}
