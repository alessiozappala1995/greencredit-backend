package com.greencredit.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.web.SecurityFilterChain;

/**
 * La classe SecurityConfig gestisce la sicurezza dell'applicativo, gestendo l'autorizzazione verso API protette
 *
 * @author Alessio Zappalà
 * @version 1.0
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Value("${spring.security.oauth2.client.provider.keycloak.issuer-uri}")
    private String issue;
    
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.csrf(csrf -> csrf.disable());
		http
		.cors(Customizer.withDefaults());
	    http
        .authorizeHttpRequests(
            requestMatcherRegistry -> requestMatcherRegistry
            	.requestMatchers("/swagger-ui/**", "/auth/session").permitAll()
                .anyRequest().authenticated()
         )
	    .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(Customizer.withDefaults()) 
        );
	    http
        .oauth2Login(oauth2 -> oauth2
            .loginPage("/oauth2/authorization/keycloak")  
            .defaultSuccessUrl("/dashboard/home", true)         
        );
	    http
        .logout(logout -> logout
                .logoutSuccessUrl("/") 
                .invalidateHttpSession(true) 
                .clearAuthentication(true)
                .deleteCookies("JSESSIONID")
        );
	    return http.build();
	}
    
    @Bean
    public JwtDecoder jwtDecoder() {
        return JwtDecoders.fromIssuerLocation(issue);
    }

}
