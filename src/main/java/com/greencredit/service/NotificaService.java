package com.greencredit.service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.greencredit.dto.NotificaDto;
import com.greencredit.model.Notifica;
import com.greencredit.repository.ContoRepository;
import com.greencredit.repository.NotificaRepository;

@Service
public class NotificaService {

	private static final Logger log = LoggerFactory.getLogger(NotificaService.class);
	
	private NotificaRepository notificaRepository;
	
	private ContoRepository contoRepository;
	
	
	@Autowired
	public NotificaService(NotificaRepository notificaRepository, ContoRepository contoRepository) {
		this.notificaRepository = notificaRepository;
		this.contoRepository = contoRepository;
	}
	
	
	public List<String> getDocumenti() {
		return null;
	}
	
	public List<Notifica> getNotifiche() {
		return null;
	}

    /**
     * Il metodo restituisce una lista di notifiche relative al conto
     * @param contoNumero
     * @return List<NotificaDto>
     */
	public List<NotificaDto> getNotificheByNumeroConto(String contoNumero) {
		
		List<Notifica> listNotifiche = notificaRepository.findNotificheByNumeroConto(contoNumero);

		return listNotifiche.stream().map(notifiche -> {
			NotificaDto dto = converterDto(notifiche);
			return dto;
		}).collect(Collectors.toList());
	}

    /**
     * Il metodo effettua la creazione di una notifica
     * @param notificaDto
     * @return NotificaDto
     */
	public NotificaDto creaNotifica(NotificaDto notificaDto) {
		
		LocalDateTime now = LocalDateTime.now(ZoneId.of("Europe/Rome"));
		notificaDto.setNotificationDate(now);
		
		Notifica notifica = converterEntity(notificaDto);
		return converterDto(notificaRepository.save(notifica));
	}
	
	/**
	 * Il metodo converte il model con il relativo DTO
	 * @param entity
	 * @return NotificaDto
	 */
	public NotificaDto converterDto(Notifica entity) {
		NotificaDto dto = new NotificaDto();
		dto.setId(entity.getId());
		dto.setAttiva(entity.isAttiva());
		dto.setMessaggio(entity.getMessaggio());
		dto.setNotificationDate(entity.getNotificationDate());
		dto.setContoAssociatoId(entity.getContoAssociato());
		return dto;
	}

	/**
	 * Il metodo converte il dto con il relativo model
	 * @param dto
	 * @return Notifica
	 */
	public Notifica converterEntity(NotificaDto dto) {
		Notifica entity = new Notifica();
		entity.setId(dto.getId());
		entity.setAttiva(dto.isAttiva());
		entity.setMessaggio(dto.getMessaggio());
		entity.setNotificationDate(dto.getNotificationDate());
		entity.setContoAssociato(dto.getContoAssociatoId());
		return entity;
	}
}
