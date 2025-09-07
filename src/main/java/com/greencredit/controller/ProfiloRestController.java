package com.greencredit.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greencredit.dto.UtenteDto;
import com.greencredit.service.UtenteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Il @RestController Profilo espone API per la gestione del profilo utente.
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@RequestMapping("profilo/")
@CrossOrigin
@Tag(name = "Profilo", description = "Profilo API")
public class ProfiloRestController {

	private static final Logger logger = LoggerFactory.getLogger(ProfiloRestController.class);
	
	UtenteService utenteService;
	
	 @Autowired
	 public ProfiloRestController(UtenteService utenteService) {
		this.utenteService = utenteService;
	}
	
	/**
	 * Il metodo mostra le info utente collegato al profilo
	 * @param utenteDto
	 * @return UtenteDto
	 */
	@GetMapping("/info")
	@Operation(summary = "Info Utente", description = "Utente info")
	public ResponseEntity<UtenteDto> infoUtente(@RequestBody UtenteDto utenteDto) {
		
		UtenteDto utente = utenteService.infoUtente(utenteDto.getId());
		return new ResponseEntity<>(utente, HttpStatus.OK);
	}
}
