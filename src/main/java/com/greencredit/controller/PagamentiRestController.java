package com.greencredit.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
 * Il @RestController Pagamenti espone API per le operazioni di pagamento.
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@RequestMapping("/pagamenti")
@CrossOrigin
@Tag(name = "Pagamenti", description = "Pagamenti API")
public class PagamentiRestController {
	
	private static final Logger logger = LoggerFactory.getLogger(PagamentiRestController.class);
	
	private TransazioneService transazioneService;
	private ContoService contoService;

	@Autowired
	public PagamentiRestController(TransazioneService transazioneService, ContoService contoService) {
		this.transazioneService = transazioneService;
		this.contoService = contoService;
	}

    /**
     * Metodo per effettuare l'operazione di bonifico
     * @param session
     * @param transazioneDto
     * @return ContoDto
     */
	@PostMapping("bonifico")
	@Operation(summary = "Esegue un bonifico", description = "Permette di effettuare uno o più bonifici.")
	public ResponseEntity<ContoDto> bonifico(HttpSession session, @RequestBody TransazioneDto transazioneDto) {
		
		ContoDto conto = new ContoDto();
		String contoAssociato = String.valueOf(transazioneDto.getContoAssociatoId());
		conto = contoService.findContoNumero(contoAssociato);
		
		if(conto.getSaldo() < transazioneDto.getImporto()) 
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		
		ContoDto contoDto = contoService.findContoNumero(contoAssociato);
		transazioneDto.setData(transazioneDto.getData());
		transazioneDto.setStato(TipoTransazione.BONIFICO.getStato());
		transazioneDto.setTipo(TipoTransazione.BONIFICO.getDescrizione());
		transazioneDto.setContoAssociatoId(contoDto.getId());
		transazioneDto.setDescrizione("Hai effettuato un bonifico di €" + transazioneDto.getImporto() + ", destinatario con IBAN: " + transazioneDto.getIban());
		transazioneService.creaTransazione(transazioneDto);
		conto = contoService.prelievo(transazioneDto.getContoAssociatoId(), transazioneDto.getImporto());
		
		return new ResponseEntity<>(conto, HttpStatus.OK);
	}

    /**
     * Metodo per effettuare il pagamento dei bollettini
     * @param session
     * @param transazioneDto
     * @return ContoDto
     */
	@PostMapping("bollettini")
	@Operation(summary = "Esegue il pagamento di un bollettino", description = "Permette di effettuare uno o più pagamenti di bollettini.")
	public ResponseEntity<ContoDto> bollettini(HttpSession session, @RequestBody TransazioneDto transazioneDto) {
		
		ContoDto conto = new ContoDto();
		String contoAssociato = String.valueOf(transazioneDto.getContoAssociatoId());
		conto = contoService.findContoNumero(contoAssociato);
		
		if(conto.getSaldo() < transazioneDto.getImporto()) 
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		
		ContoDto contoDto = contoService.findContoNumero(contoAssociato);
		transazioneDto.setData(transazioneDto.getData());
		transazioneDto.setStato(TipoTransazione.PAGAMENTO.getStato());
		transazioneDto.setTipo(TipoTransazione.PAGAMENTO.getDescrizione());
		transazioneDto.setContoAssociatoId(contoDto.getId());
		transazioneDto.setDescrizione("Hai effettuato un pagamento di €" + transazioneDto.getImporto());
		transazioneService.creaTransazione(transazioneDto);
		conto = contoService.prelievo(transazioneDto.getContoAssociatoId(), transazioneDto.getImporto());
		
		return new ResponseEntity<>(conto, HttpStatus.OK);
	}

    /**
     * Metodo per effettuare l'operazione di ricarica telefonica
     * @param session
     * @param transazioneDto
     * @return ContoDto
     */
	@PostMapping("ricarica")
	@Operation(summary = "Esegue un ricarica telefonica", description = "Permette di effettuare una o più ricariche telefoniche.")
	public ResponseEntity<ContoDto> ricaricaTelefonica(HttpSession session, @RequestBody TransazioneDto transazioneDto) {
		
		ContoDto conto = new ContoDto();
		String contoAssociato = String.valueOf(transazioneDto.getContoAssociatoId());
		conto = contoService.findContoNumero(contoAssociato);
		
		if(conto.getSaldo() < transazioneDto.getImporto())
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		
		ContoDto contoDto = contoService.findContoNumero(contoAssociato);
		transazioneDto.setData(transazioneDto.getData());
		transazioneDto.setStato(TipoTransazione.PAGAMENTO.getStato());
		transazioneDto.setTipo(TipoTransazione.PAGAMENTO.getDescrizione());
		transazioneDto.setContoAssociatoId(contoDto.getId());
		transazioneDto.setDescrizione("Hai effettuato una ricarica di €" + transazioneDto.getImporto());
		transazioneService.creaTransazione(transazioneDto);
		conto = contoService.prelievo(transazioneDto.getContoAssociatoId(), transazioneDto.getImporto());
		
		return new ResponseEntity<>(conto, HttpStatus.OK);
	}
}
