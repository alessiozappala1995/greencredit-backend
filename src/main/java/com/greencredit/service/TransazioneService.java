package com.greencredit.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.greencredit.dto.TransazioneDto;
import com.greencredit.model.Conto;
import com.greencredit.model.Notifica;
import com.greencredit.model.Transazione;
import com.greencredit.repository.ContoRepository;
import com.greencredit.repository.NotificaRepository;
import com.greencredit.repository.TransazioneRepository;

import jakarta.transaction.Transactional;

/**
 * Il @Service  gestisce le operazioni relative alle transazioni.
 * 
 * @author Alessio Zappalà
 * @version 1.0
 */
@Service
public class TransazioneService {

	private static final Logger log = LoggerFactory.getLogger(TransazioneService.class);
	
	private TransazioneRepository transazioneRepository;
	private ContoRepository contoRepository;
	private NotificaRepository notificaRepository;
	
	@Autowired
	public TransazioneService(TransazioneRepository transazioneRepository, ContoRepository contoRepository, NotificaRepository notificaRepository) {
		this.transazioneRepository = transazioneRepository;
		this.contoRepository = contoRepository;
		this.notificaRepository = notificaRepository;
	}
	
	/**
	 * Il metodo crea una nuova transazione
	 * @param transazioneDto
	 * @return TransazioneDto
	 */
	@Transactional
	public TransazioneDto creaTransazione(TransazioneDto transazioneDto) {
		Transazione transazioneEntity = converterEntity(transazioneDto);
		Notifica notificaEntity = new Notifica();
		
		notificaEntity.setAttiva(true);
		notificaEntity.setContoAssociato(transazioneDto.getContoAssociatoId());
		notificaEntity.setMessaggio(transazioneDto.getDescrizione());
		notificaEntity.setNotificationDate(transazioneDto.getData());
		
		notificaRepository.save(notificaEntity);
		return converterDto(transazioneRepository.save(transazioneEntity));
	}


    /**
     * Il metodo restituisce una lista di transazioni relative ad un conto
     * @param tipo
     * @return List<TransazioneDto>
     */
	public List<TransazioneDto> findTransazioniByContoNumero(String tipo) {
		
		List<Transazione> listTransazioni = transazioneRepository.findTransazioniByContoNumero(tipo);
		
		return listTransazioni.stream().map(transazioni -> {
			TransazioneDto dto = converterDto(transazioni);
			return dto;
		}).collect(Collectors.toList());
	}
	
	/**
	 * Il metodo converte il model con il relativo DTO
	 * @param entity
	 * @return TransazioneDto
	 */
	public TransazioneDto converterDto(Transazione entity) {
		TransazioneDto dto = new TransazioneDto();
		dto.setId(entity.getId());
		dto.setTipo(entity.getTipo());
		dto.setImporto(entity.getImporto());
		dto.setData(entity.getData());
		dto.setStato(entity.getStato());
		dto.setDescrizione(entity.getDescrizione());
	    dto.setContoAssociatoId(entity.getContoAssociato().getId());
	    
		return dto;
	}
	
	/**
	 * Il metodo converte il dto con il relativo model
	 * @param dto
	 * @return Transazione
	 */
	public Transazione converterEntity(TransazioneDto dto) {
		Transazione entity = new Transazione();
		entity.setId(dto.getId());
		entity.setImporto(dto.getImporto());
		entity.setTipo(dto.getTipo());
		entity.setDescrizione(dto.getDescrizione());
		entity.setData(dto.getData());
		entity.setStato(dto.getStato());
		entity.setContoAssociato(contoRepository.findById(dto.getContoAssociatoId()).orElseThrow(() -> new RuntimeException("Conto non trovato")));
		return entity;
	}
}
