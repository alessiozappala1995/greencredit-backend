package com.greencredit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.greencredit.model.Transazione;

@Repository
public interface TransazioneRepository extends JpaRepository<Transazione, Long> {

    /**
     * La query torna una lista di transazioni associate al conto
     * @param contoNumero
     * @return List<Transazione>
     */
	@Query(value = "SELECT t.* " + "FROM public.transazione t " + "JOIN public.conto c ON t.conto_id = c.conto_id "
			+ "WHERE c.conto_numero = :contoNumero " + "ORDER BY t.transazione_data DESC", nativeQuery = true)
	List<Transazione> findTransazioniByContoNumero(@Param("contoNumero") String contoNumero);

}
