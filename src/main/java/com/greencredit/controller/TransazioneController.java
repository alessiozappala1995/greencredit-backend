package com.greencredit.controller;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greencredit.dto.TransazioneDto;
import com.greencredit.service.TransazioneService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

/**
 * Il @RestController Transazioni espone API per la gestione delle operazioni relative alle transazioni.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@RequestMapping("/transazioni")
@CrossOrigin
@Tag(name = "Transazioni", description = "Transazioni API")
public class TransazioneController {

private static final Logger logger = LoggerFactory.getLogger(TransazioneController.class);
	
	private TransazioneService transazioneService;
	
	@Autowired
	public TransazioneController(TransazioneService transazioneService) {
		this.transazioneService = transazioneService;
	}

    /**
     * Crea una nuova transazione nel sistema e restituisce il relativo DTO.
     * @param transazione Il {@link TransazioneDto} che contiene i dettagli della transazione da creare.
     * Non deve essere {@code null}.
     * @throws IllegalArgumentException Se i dati della transazione non sono validi o se si verifica un errore
     * durante la creazione della transazione.
     * @return TransazioneDto
     */
	@PostMapping("/crea")
	@Operation(summary = "Nuova transazione", description = "Crea una nuova transazione ad ogni movimento")
	public ResponseEntity<TransazioneDto> creaTransazione(@RequestBody TransazioneDto transazione) {
		TransazioneDto dto =  transazioneService.creaTransazione(transazione);
		return new ResponseEntity<>(dto, HttpStatus.CREATED);
	}
	
	/**
	 * Recuoera le transazioni in base al tipo
	 * @param session
	 * @param numeroConto
	 * @return List<TransazioneDto>
	 */
	@GetMapping("/{numeroConto}")
	@Operation(summary = "Recupera le transazioni", description = "Le transazione salvate nel DB vengono recuperate tramite il numero del conto")
	public ResponseEntity<List<TransazioneDto>> getTransazioneForType(HttpSession session, @PathVariable String numeroConto) {
		List<TransazioneDto> dto =  transazioneService.findTransazioniByContoNumero(numeroConto);
		return new ResponseEntity<>(dto, HttpStatus.CREATED);
	}
}
