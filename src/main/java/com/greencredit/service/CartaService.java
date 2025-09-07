package com.greencredit.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.greencredit.dto.CartaDto;
import com.greencredit.model.Carta;
import com.greencredit.repository.CartaRepository;


@Service
public class CartaService {

	private static final Logger log = LoggerFactory.getLogger(CartaService.class);
	
	private CartaRepository cartaRepository;
	
	@Autowired
	public CartaService(CartaRepository cartaRepository) {
		this.cartaRepository = cartaRepository;
	}
	
	public List<CartaDto> getCarteInfo(long contoId){
		
		List<Carta> carte = cartaRepository.findCartaInfoByContoId(contoId);
		
		if (carte.isEmpty())
	       return null;
		
	    return carte.stream().map(this::converterDto).toList();
	}
	
	public CartaDto ricaricaCartaPrepagata(double IDcard){
		return null;
	}
	
	public Boolean bloccoCarta(long contoId, String cartaNumero){
		int updated = cartaRepository.bloccaCartaByNumeroConto(contoId, cartaNumero);
		return true;
	}
	
	/**
	 * Il metodo converte il model con il relativo DTO
	 * 
	 * @param entity
	 * @return CartaDto
	 */
	public CartaDto converterDto(Carta entity) {
		CartaDto dto = new CartaDto();
		dto.setId(entity.getId());
		dto.setTipo(entity.getTipo());
		dto.setAttiva(entity.isAttiva());
		dto.setNumeroCarta(entity.getNumeroCarta());
		dto.setScadenza(entity.getScadenza());
		return dto;
	}

	/**
	 * Il metodo converte il dto con il relativo model
	 * 
	 * @param dto
	 * @return Carta
	 */
	public Carta converterEntity(CartaDto dto) {
		Carta entity = new Carta();
		entity.setId(dto.getId());
		entity.setTipo(dto.getTipo());
		entity.setAttiva(dto.isAttiva());
		entity.setNumeroCarta(dto.getNumeroCarta());
		entity.setScadenza(dto.getScadenza());
		return entity;
	}
	
}
