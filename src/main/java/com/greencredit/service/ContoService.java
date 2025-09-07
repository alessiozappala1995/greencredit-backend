package com.greencredit.service;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.greencredit.dto.ContoDto;
import com.greencredit.dto.TransazioneDto;
import com.greencredit.dto.UtenteDto;
import com.greencredit.model.Conto;
import com.greencredit.model.Transazione;
import com.greencredit.model.Utente;
import com.greencredit.repository.ContoRepository;
import com.greencredit.repository.UtenteRepository;

/**
 * Il @Service gestisce le operazioni relative al conto.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Service
public class ContoService {

	private static final Logger log = LoggerFactory.getLogger(ContoService.class);

	private ContoRepository contoRepository;

	private UtenteRepository utenteRepository;

	private UtenteService utenteService;

	private TransazioneService transazioneService;

	@Autowired
	public ContoService(ContoRepository contoRepository, UtenteRepository utenteRepository,
			TransazioneService transazioneService, UtenteService utenteService) {
		this.contoRepository = contoRepository;
		this.utenteRepository = utenteRepository;
		this.transazioneService = transazioneService;
		this.utenteService = utenteService;
	}

    /**
     * Il metodo associa un conto ad un utente presente nel DB
     * @param contoId
     * @param utenteId
     */
	@Transactional
	public void associaContoAUtente(long contoId, long utenteId) {
		Conto conto = contoRepository.findById(contoId).orElseThrow(() -> new RuntimeException("Conto non trovato"));

		Utente utente = utenteRepository.findById(utenteId)
				.orElseThrow(() -> new RuntimeException("Utente non trovato"));

		conto.getUtenti().add(utente);
		utente.getContiBancari().add(conto);

		contoRepository.save(conto);
		utenteRepository.save(utente);
	}

    /**
     * Il metodo restituisce il numero degli utenti
     * @param contoId
     * @return numero utenti
     */
	public Long findUtentiByContoId(long contoId) {
		return contoRepository.countUtentiByContoId(contoId);
	};

	/**
	 * Il metodo restituisce un conto
	 * @param contoNumero
	 * @return ContoDto
	 */
	public ContoDto findContoNumero(String contoNumero) {
		
		Conto conto = contoRepository.findContoByNumero(contoNumero);
		return converterDto(conto);
	};

	/**
	 * Il metodo restituisce una lista di utenti
	 * @param contoNumero
	 * @return List<UtenteDto>
	 */
	public List<UtenteDto> findUtentiByContoNumero(String contoNumero) {

		List<Utente> listUtenti = contoRepository.findUtentiByNumeroConto(contoNumero);

		return listUtenti.stream().map(utenti -> {
			UtenteDto dto = utenteService.converterDto(utenti);
			return dto;
		}).collect(Collectors.toList());
	};

	/**
	 * Il metodo crea un conto
	 * @param contoDto
	 * @return ContoDto
	 */
	@Transactional
	public ContoDto creaConto(ContoDto contoDto) {

		Conto contoEntity = converterEntity(contoDto);

		Date dataCorrente = new Date();
		String numeroConto = generaNumeroUnivoco(contoEntity);
		String iban = generaIban(contoEntity);

		contoEntity.setNumero(numeroConto);
		contoEntity.setData(dataCorrente);
		contoEntity.setIban(iban);

		return converterDto(contoRepository.save(contoEntity));
	};

    /**
     * Il metodo restituisce le informazioni relative al conto
     * @param contoId
     * @return ContoDto
     */
	@Transactional
	public ContoDto infoConto(Long contoId) {

		Conto conto = contoRepository.findById(contoId).orElseThrow(() -> new RuntimeException("Conto non trovato"));

		ContoDto contoDto = converterDto(conto);
		return contoDto;
	};

	/**
	 * Il metodo restituisce la lista delle transazioni relative al conto
	 * @param contoId
	 * @param tipo
	 * @return List<TransazioneDto>
	 */
	public List<TransazioneDto> getTransazioniByContoAndTipo(Long contoId, String tipo) {

		List<Transazione> listTransazioni = contoRepository.findTransazioniByContoIdAndTipo(contoId, tipo);

		return listTransazioni.stream().map(transazione -> {
			TransazioneDto dto = transazioneService.converterDto(transazione);
			return dto;
		}).collect(Collectors.toList());
	}

	/**
	 * Il metodo permette di depositare soldi nel conto
	 * @param contoId
	 * @param importo
	 * @return ContoDto
	 */
	@Transactional
	public ContoDto deposito(long contoId, double importo) {

		Conto conto = contoRepository.findById(contoId).orElseThrow(() -> new RuntimeException("Conto non trovato"));

		conto.setSaldo(conto.getSaldo() + importo);
		contoRepository.save(conto);
		return converterDto(conto);
	};

	/**
	 * Il metodo permette di prelevare soldi nel conto
	 * @param contoId
	 * @param importo
	 * @return ContoDto
	 */
	@Transactional
	public ContoDto prelievo(long contoId, double importo) {
		
	    Conto conto = contoRepository.findById(contoId)
	        .orElseThrow(() -> new RuntimeException("Conto non trovato"));
	    
	    if (conto.getSaldo() < importo)
	    	throw new RuntimeException("Saldo insufficiente");
	    
	    double nuovoSaldo = conto.getSaldo() - importo;
	    contoRepository.aggiornaSaldo(contoId, nuovoSaldo);
	    
	    return converterDto(conto);
	}

    /**
     * Il metodo permette di bloccare il conto e il relativo account
     * @param numeroConto
     * @return ContoDto
     * @throws Exception
     */
	public Boolean bloccoConto(String numeroConto){
		Conto conto = contoRepository.findContoByNumero(numeroConto);
		contoRepository.bloccaConto(numeroConto);
		return true;
	};

	/**
	 * Il metodo converte il model con il relativo DTO
	 * @param entity
	 * @return ContoDto
	 */
	public ContoDto converterDto(Conto entity) {
		ContoDto dto = new ContoDto();
		dto.setId(entity.getId());
		dto.setTipo(entity.getTipo());
		dto.setNumero(entity.getNumero());
		dto.setIban(entity.getIban());
		dto.setAttivo(entity.isAttivo());
		dto.setData(entity.getData());
		dto.setSaldo(entity.getSaldo());
		return dto;
	}

	/**
	 * Il metodo converte il dto con il relativo model
	 * @param dto
	 * @return Conto
	 */
	public Conto converterEntity(ContoDto dto) {
		Conto entity = new Conto();
		entity.setId(dto.getId());
		entity.setTipo(dto.getTipo());
		entity.setNumero(dto.getNumero());
		entity.setIban(dto.getIban());
		entity.setAttivo(dto.isAttivo());
		entity.setData(dto.getData());
		entity.setSaldo(dto.getSaldo());
		return entity;
	}

    /**
     * Il metodo genera un numero univoco da associare alla creazione del conto
     * @param conto
     * @return
     */
	private String generaNumeroUnivoco(Conto conto) {
		String shortNumericUUID;
		do {
			UUID uuid = UUID.randomUUID();
			String numeroUUID = uuid.toString().replaceAll("[^0-9]", "");
			shortNumericUUID = numeroUUID.substring(0, 8);
			conto = contoRepository.findContoByNumero(shortNumericUUID);
		} while (conto != null);

		return shortNumericUUID;
	}

    /**
     * Il metodo genera un IBAN randomico da associare alla creazione del conto
     * @param conto
     * @return
     */
	public String generaIban(Conto conto) {
		String shortIbanUUID = null;
		String paeseCode = "IT";

		do {
			UUID uuid = UUID.randomUUID();
			String ibanUUID = uuid.toString().replaceAll("[^0-9]", "");
			if (ibanUUID.length() >= 25) {
				shortIbanUUID = ibanUUID.substring(0, 25);
				conto = contoRepository.findcontoByIban(shortIbanUUID);
			}
		} while (conto != null);

		return paeseCode + shortIbanUUID;
	}

}
