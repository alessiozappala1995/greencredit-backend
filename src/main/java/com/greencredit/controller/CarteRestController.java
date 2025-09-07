package com.greencredit.controller;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greencredit.dto.CartaDto;
import com.greencredit.dto.TransazioneDto;
import com.greencredit.service.CartaService;
import com.greencredit.util.TipoTransazione;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

/**
 * Il @RestController espone API REST per la gestione delle operazioni relative alla carta.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@CrossOrigin
@RequestMapping("/carte")
@Tag(name = "Carte", description = "LA CLASSE CARD")
public class CarteRestController {

	private static final Logger logger = LoggerFactory.getLogger(CarteRestController.class);
	private CartaService carteService;
	
	@Autowired
	public CarteRestController(CartaService carteService) {
		this.carteService = carteService;
	}

    /**
     * Il metodo restituisce un elenco di carte
     * @param session
     * @param contoId
     * @return List<CartaDto>
     */
	@GetMapping("/info/{contoId}")
	@Operation(summary = "Le mie carte", description = "Restituisce un elenco di carte di debito e prepagate.")
	public ResponseEntity<List<CartaDto>> getInfoCarte(HttpSession session, @PathVariable long contoId) {
		List<CartaDto> listCard = carteService.getCarteInfo(contoId);
		return new ResponseEntity<>(listCard, HttpStatus.OK);
	}

    /**
     * Il metodo permette di fare la ricarica ad una carta
     * @param session
     * @param transazioneDto
     * @return CartaDto
     */
	@PostMapping("/ricarica")
	@Operation(summary = "Ricarica carta prepagata", description = "Ricarica carta prepagata")
	public ResponseEntity<CartaDto> ricaricaCartaPrepagata(HttpSession session, @RequestBody TransazioneDto transazioneDto) {
		
		LocalDateTime now = LocalDateTime.now(ZoneId.of("Europe/Rome"));
		transazioneDto.setData(now);
		transazioneDto.setStato(TipoTransazione.ACCREDITO.getStato());
		transazioneDto.setTipo(TipoTransazione.ACCREDITO.getDescrizione());
		CartaDto carta = carteService.ricaricaCartaPrepagata(transazioneDto.getImporto());

		return new ResponseEntity<>(carta, HttpStatus.OK);
	}

    /**
     * Il metodo permette di bloccare una carta
     * @param contoId
     * @param numeroCarta
     * @return Boolean
     */
	@PutMapping("/blocco/{contoId}/{numeroCarta}")
	@Operation(summary = "Blocco Carta", description = "Blocco carta per furto o smarrimento")
	@Transactional(rollbackFor = { Exception.class })
	public ResponseEntity<Boolean> bloccoCarta(@PathVariable long contoId, @PathVariable String numeroCarta) {
		Boolean update = carteService.bloccoCarta(contoId, numeroCarta);
		return new ResponseEntity<>(update, HttpStatus.OK);
	}

}
