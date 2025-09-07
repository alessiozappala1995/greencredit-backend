package com.greencredit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.greencredit.model.Utente;

@Repository
public interface UtenteRepository extends JpaRepository<Utente, Long>{

}
