package com.greencredit.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.greencredit.dto.UtenteDto;
import com.greencredit.service.ContoService;
import com.greencredit.service.UtenteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

/**
 * Il @RestController Utenti espone API per la gestione delle operazioni relative agli utenti.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@CrossOrigin
@RequestMapping("/utenti")
@Tag(name = "Utenti", description = "Utente API")
public class UtentiRestController {

	private static final Logger logger = LoggerFactory.getLogger(UtentiRestController.class);

	private UtenteService utenteService;
	private ContoService contoService;

	@Autowired
	public UtentiRestController(UtenteService utenteService, ContoService contoService) {
		this.utenteService = utenteService;
		this.contoService = contoService;
	}

	/**
	 * Crea un utente
	 * @param utente
	 * @return UtenteDto
	 */
	@PostMapping("/crea")
	@Operation(summary = "Aggiungi Utente", description = "Crea un nuovo utente nel DB")
	public ResponseEntity<UtenteDto> creaUtente(@RequestBody UtenteDto utente) {
		UtenteDto nuovoUtente = utenteService.converterDto(utenteService.creaUtente(utente));
		return new ResponseEntity<>(nuovoUtente, HttpStatus.CREATED);
	}
	
	/**
	 * Modifica un utente
	 * @param utenteDto
	 * @return UtenteDto
	 */
	@PutMapping("/modifica")
	@Operation(summary = "Modifica Utente", description = "Modifica un utente esistente nel DB")
	public ResponseEntity<UtenteDto> modificaUtente(@RequestBody UtenteDto utenteDto) {
		UtenteDto nuovoUtente = utenteService.converterDto(utenteService.modificaUtente(utenteDto.getId(), utenteDto));
		return new ResponseEntity<>(nuovoUtente, HttpStatus.CREATED);
	}
	
	/**
	 * Elimina un utente
	 * @param utenteId
	 * @return String
	 */
	@DeleteMapping("/elimina")
	@Operation(summary = "Elimina Utente", description = "Elimina un utente dal DB")
	public ResponseEntity<String> eliminaUtente(@RequestParam long utenteId) {
		utenteService.eliminaUtente(utenteId);
		return new ResponseEntity<>("L'utente è stato eliminato", HttpStatus.OK);
	}

	/**
	 * Ritorna gli utenti associati al conto
	 * @param session
	 * @param contoNumero
	 * @return List<UtenteDto>
	 */
	@GetMapping("/info/{contoNumero}")
	@Operation(summary = "Informazioni utenti associati", description = "Torna informazioni relative agli utenti associati al conto")
	public ResponseEntity<List<UtenteDto>> findUtentiByNumeroConto(HttpSession session, @PathVariable String contoNumero){
		List<UtenteDto> listaUtenti = contoService.findUtentiByContoNumero(contoNumero);
        return new ResponseEntity<>(listaUtenti, HttpStatus.OK);
	}
}
