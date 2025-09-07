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

import com.greencredit.dto.NotificaDto;
import com.greencredit.service.NotificaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

/**
 * Il @RestController espone API REST per la gestione dei messaggi.
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@CrossOrigin
@RequestMapping("/comunicazioni")
@Tag(name = "Comunicazioni", description = "LA CLASSE ComunicazioniRestController")
public class ComunicazioniRestController {
	
	 private static final Logger logger = LoggerFactory.getLogger(ComunicazioniRestController.class);
	 
	 private NotificaService notificaService;
	 
	 @Autowired
	 public ComunicazioniRestController(NotificaService notificaService) {
		this.notificaService = notificaService;
	}

    /**
     * Il metodo restituisce le notifiche relative al conto
     * @param session
     * @param contoNumero
     * @return List<NotificaDto>
     */
	@GetMapping("/notifiche/{contoNumero}")
	@Operation(summary = "Info utenti associati", description = "Torna informazioni relative agli utenti associati al conto")
	public ResponseEntity<List<NotificaDto>> findNotificheByNumeroConto(HttpSession session, @PathVariable String contoNumero){
		List<NotificaDto> listaUtenti = notificaService.getNotificheByNumeroConto(contoNumero);
        return new ResponseEntity<>(listaUtenti, HttpStatus.OK);
	}

    /**
     * Il metodo crea una notifica
     * @param notificaDto
     * @return NotificaDto
     */
	@PostMapping("/crea-notifica")
	@Operation(summary = "Notifiche", description = "Notifiche inviate alla banca")
	public ResponseEntity<NotificaDto> creaNotifica(@RequestBody NotificaDto notificaDto) {
		
		NotificaDto notifica = notificaService.creaNotifica(notificaDto);
		return new ResponseEntity<>(notifica, HttpStatus.OK);
	}
}
