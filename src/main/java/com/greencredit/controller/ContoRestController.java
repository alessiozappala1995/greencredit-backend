package com.greencredit.controller;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.greencredit.dto.ContoDto;
import com.greencredit.dto.TransazioneDto;
import com.greencredit.service.ContoService;
import com.greencredit.service.TransazioneService;
import com.greencredit.util.TipoTransazione;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

/**
 * Il @RestController espone API REST per la gestione delle operazioni relative al conto.
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@CrossOrigin
@RequestMapping("/conti")
@Tag(name = "Conto", description = "Conto API")
public class ContoRestController {

	private static final Logger logger = LoggerFactory.getLogger(ContoRestController.class);
	private ContoService contoService;
	private TransazioneService transazioneService;

	@Autowired
	public ContoRestController(ContoService contoService, TransazioneService transazioneService) {
		this.contoService = contoService;
		this.transazioneService = transazioneService;
	}
	
	/**
	 * Ritorna informazioni relative al conto
	 * @param session
	 * @param contoId
	 * @return ContoDto
	 */
	@GetMapping("/info/{contoId}")
	@Operation(summary = "Info conto", description = "Torna informazioni relative al conto")
	public ResponseEntity<ContoDto>infoContoById(HttpSession session, @PathVariable Long contoId){
		ContoDto infoConto = contoService.infoConto(contoId);
        return new ResponseEntity<>(infoConto, HttpStatus.OK);
	}
	
	/**
	 * Ritorna informazioni relative al conto
	 * @param session
	 * @param numeroConto
	 * @return ContoDto
	 */
	@GetMapping("/numero/{numeroConto}")
	@Operation(summary = "Info conto tramite numero conto", description = "Torna informazioni relative al conto attraverso il numero")
	public ResponseEntity<ContoDto>infoContoByNumero(HttpSession session, @PathVariable String numeroConto){
		ContoDto infoConto = contoService.findContoNumero(numeroConto);
        return new ResponseEntity<>(infoConto, HttpStatus.OK);
	}

    /**
     * Endpoint per creare un nuovo conto
     * @param session
     * @param contoDto
     * @return ContoDto
     */
	@PostMapping(value = "/crea")
	@Operation(summary = "Nuovo conto corrente", description = "Creare un nuovo conto corrente")
    public ResponseEntity<ContoDto> creaConto(HttpSession session, @RequestBody ContoDto contoDto) {
		ContoDto nuovoConto = contoService.creaConto(contoDto);
        return new ResponseEntity<>(nuovoConto, HttpStatus.CREATED);
    }

    /**
     * Endpoint per associare un Conto a un Utente
     * @param utenteId
     * @param contoId
     * @return Avviso
     */
	@PostMapping("/utenti/{utenteId}/conti/{contoId}")
	@Operation(summary = "Associa Conto a Utente", description = "Endpoint per associare un Conto ad un Utente")
	public ResponseEntity<String> associaContoUtente(@PathVariable Long utenteId, @PathVariable Long contoId) {
		try {
			contoService.associaContoAUtente(contoId, utenteId);
			return new ResponseEntity<>("Conto associato con successo all'utente", HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("Errore nell'associare il conto", HttpStatus.BAD_REQUEST);
		}
	}
	
	/**
	 * Verifica quanti utenti sono associati al conto attraverso una COUNT
	 * @param session
	 * @param contoId
	 * @return il numero di utenti associati
	 */
	@GetMapping("/utenti_associati/{contoId}")
	@Operation(summary = "Utenti Associati al conto", description = "La lista di utenti che sono assocciati al conto")
	public ResponseEntity<Long> findUtentiAssociatiAlConto(HttpSession session, @PathVariable long contoId) {
		Long listUtenti = contoService.findUtentiByContoId(contoId);
		return new ResponseEntity<>(listUtenti, HttpStatus.OK);
	}

	/**
	 * Ritorna una lista di transazioni
	 * @param session
	 * @param contoId
	 * @param tipo
	 * @return
	 */
	@GetMapping("/archivio/{contoId}/transazioni")
	@Operation(summary = "Archivio pagamenti", description = "Archivio pagamenti")
	public ResponseEntity<List<TransazioneDto>> archivioPAgamenti(HttpSession session, @PathVariable Long contoId, @RequestParam String tipo){
		List<TransazioneDto> listaTransazioni = contoService.getTransazioniByContoAndTipo(contoId, tipo);
        return new ResponseEntity<>(listaTransazioni, HttpStatus.CREATED);
	}

    /**
     * Modifica il saldo corrente dopo un deposito
     * @param session
     * @param transazioneDto
     * @return ContoDto
     */
	@PutMapping("/deposito")
	@Operation(summary = "deposito", description = "deposito")
	public ResponseEntity<ContoDto> deposito(HttpSession session, @RequestBody TransazioneDto transazioneDto) {
		
		LocalDateTime now = LocalDateTime.now(ZoneId.of("Europe/Rome"));
		transazioneDto.setData(now);
		transazioneDto.setStato(TipoTransazione.DEPOSITO.getStato());
		transazioneDto.setTipo(TipoTransazione.DEPOSITO.getDescrizione());
		
		transazioneService.creaTransazione(transazioneDto);
		return new ResponseEntity<>(contoService.deposito(transazioneDto.getContoAssociatoId(), transazioneDto.getImporto()), HttpStatus.OK);
	}

    /**
     * Modifica il saldo corrente dopo un prelievo
     * @param session
     * @param transazioneDto
     * @return ContoDto
     * @throws Exception
     */
	@PutMapping("/prelievo")
	@Operation(summary = "prelievo", description = "prelievo")
	public ResponseEntity<ContoDto> prelievo(HttpSession session, @RequestBody TransazioneDto transazioneDto) throws Exception {
		
		LocalDateTime now = LocalDateTime.now(ZoneId.of("Europe/Rome"));
		transazioneDto.setData(now);
		ContoDto prelievo = contoService.prelievo(transazioneDto.getContoAssociatoId(), transazioneDto.getImporto());
		
		if(prelievo == null) {
			transazioneDto.setTipo(TipoTransazione.RIFIUTO.getDescrizione());
			transazioneDto.setTipo(TipoTransazione.RIFIUTO.getStato());
			transazioneDto.setDescrizione("Mancanza di disponibilità");
			transazioneService.creaTransazione(transazioneDto);
			return new ResponseEntity<>(prelievo, HttpStatus.NOT_ACCEPTABLE);
		}
		
		transazioneDto.setTipo(TipoTransazione.PRELIEVO.getDescrizione());
		transazioneDto.setStato(TipoTransazione.PRELIEVO.getStato());
		transazioneService.creaTransazione(transazioneDto);
		return new ResponseEntity<>(prelievo, HttpStatus.ACCEPTED);
	}

    /**
     * Modifica lo stato attivo del conto a false
     * @param session
     * @param numeroConto
     * @return ContoDto
     * @throws Exception
     */
	@GetMapping("/blocco/{numeroConto}")
	@Operation(summary = "bloccoConto", description = "blocca il Conto")
	public ResponseEntity<Boolean> bloccoConto(HttpSession session, @PathVariable String numeroConto) throws Exception {
		return new ResponseEntity<>(contoService.bloccoConto(numeroConto), HttpStatus.OK);
	}

}
