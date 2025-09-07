package com.greencredit.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

/**
 * Il @RestController espone API REST per la gestione della sessione utente.
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@RestController
@CrossOrigin
@RequestMapping("/auth")
@Tag(name = "AuthRestController", description = "aaa")
public class AuthRestController {

    /**
     * Metodo per il recupero delle informazioni utente dal Token JWT
     * @param jwt
     * @param session
     * @return Claim
     */
	@GetMapping("/session")
    public Map<String, String> getInfoUtente(@AuthenticationPrincipal Jwt jwt, HttpSession session) {
		
		String username = jwt.getClaimAsString("preferred_username");  
        String email = jwt.getClaimAsString("email");
        
        session.setAttribute("sessionID", session.getId());
		session.setAttribute("username", username);
		session.setAttribute("email", email);
        
        Map<String, String> sessionClaim = new HashMap<String, String>();
        sessionClaim.put("numero_conto", jwt.getClaimAsString("numero_conto"));
        sessionClaim.put("sessionID", session.getId());
        
		return sessionClaim;
    }

    /**
     * Metodo per effettuare il logout
     * @param session
     * @return OK
     */
	@GetMapping("/logout")
	public ResponseEntity<?> getLogout(HttpSession session) {
	    session.invalidate();
	    return ResponseEntity.ok().build();
	}
	
}
