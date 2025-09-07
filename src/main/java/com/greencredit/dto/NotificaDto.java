package com.greencredit.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

/**
 * Questa classe rappresenta un Data Transfer Object (DTO) per la classe Notifica.
 * Viene utilizzata per gestire i dati inerenti alle notifiche del sistema ( messaggi di pagamento )
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
@Setter
public class NotificaDto {

	private Long id;
	private String messaggio;
	private LocalDateTime notificationDate;
	private boolean attiva;
	private Long contoAssociatoId;

    public NotificaDto(){}
}
