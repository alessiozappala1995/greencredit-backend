package com.greencredit.controller;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greencredit.dto.TransazioneDto;
import com.greencredit.util.TipoTransazione;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

/**
 * Il @RestController Finanziamenti espone API per la gestione dei finanziamenti.
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@RequestMapping("/finanziamenti")
@CrossOrigin
@Tag(name = "Finanziamenti", description = "La classe finanziamenti")
public class FinanziamentiRestController {
	
	private static final Logger logger = LoggerFactory.getLogger(FinanziamentiRestController.class);

}
