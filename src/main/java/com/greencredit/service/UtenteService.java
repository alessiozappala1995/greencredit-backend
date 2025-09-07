package com.greencredit.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.greencredit.dto.UtenteDto;
import com.greencredit.model.Utente;
import com.greencredit.repository.UtenteRepository;

@Service
public class UtenteService {

	private static final Logger log = LoggerFactory.getLogger(UtenteService.class);

	private UtenteRepository utenteRepository;

	@Autowired
	public UtenteService(UtenteRepository utenteRepository) {
		this.utenteRepository = utenteRepository;
	}

	/**
	 * Il metodo crea un nuovo utente
	 * @param dto
	 * @return Utente
	 */
	public Utente creaUtente(UtenteDto dto) {
		Utente utente = converterEntity(dto);
		return utenteRepository.save(utente);
	};

	/**
	 * Il metodo modifica un utente esistente
	 * @param utenteId
	 * @param dto
	 * @return Utente
	 */
	public Utente modificaUtente(long utenteId, UtenteDto dto) {
		
		Utente utente = utenteRepository.findById(utenteId).orElseThrow(() -> new RuntimeException("Utente non trovato"));
		dto.setId(utenteId);
		utente = converterEntity(dto);
		return utenteRepository.save(utente);
	};

	/**
	 * Il metodo elimina un utente
	 * @param utenteId
	 */
	public void eliminaUtente(long utenteId) {

		Utente utente = utenteRepository.findById(utenteId).orElseThrow(() -> new RuntimeException("Utente non trovato"));
		utenteRepository.deleteById(utente.getId());
	};
	
	
	/**
	 * Il metodo restituisce le informazioni dell'utente
	 * @param utenteId
	 */
	public UtenteDto infoUtente(long utenteId) {

		Utente utente = utenteRepository.findById(utenteId).orElseThrow(() -> new RuntimeException("Utente non trovato"));
		return converterDto(utente);
	};

	/**
	 * Il metodo converte il model con il relativo DTO
	 * @param entity
	 * @return UtenteDto
	 */
	public UtenteDto converterDto(Utente entity) {
		UtenteDto dto = new UtenteDto();
		dto.setId(entity.getId());
		dto.setNome(entity.getNome());
		dto.setCognome(entity.getCognome());
		dto.setAnno(entity.getAnno());
		dto.setCodiceFiscale(entity.getCodiceFiscale());
		dto.setCodiceUtente(entity.getCodiceUtente());
		dto.setTelefono(entity.getTelefono());
		dto.setEmail(entity.getEmail());
		return dto;
	}

	/**
	 * Il metodo converte il dto con il relativo model
	 * @param dto
	 * @return Utente
	 */
	public Utente converterEntity(UtenteDto dto) {
		Utente entity = new Utente();
		entity.setId(dto.getId());
		entity.setNome(dto.getNome());
		entity.setCognome(dto.getCognome());
		entity.setAnno(dto.getAnno());
		entity.setCodiceFiscale(dto.getCodiceFiscale());
		entity.setCodiceUtente(dto.getCodiceUtente());
		entity.setTelefono(dto.getTelefono());
		entity.setEmail(dto.getEmail());
		return entity;
	}
}
