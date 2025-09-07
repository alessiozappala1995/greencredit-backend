package com.greencredit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.greencredit.model.Carta;

@Repository
public interface CartaRepository extends JpaRepository<Carta, Long> {

    /**
     * La query ritorna tutte le informazioni della cata associati al conto
     * @param contoId
     * @return infoConto
     */
	@Query(value = """
			SELECT c.*, ct.conto_iban
			FROM carta c
			JOIN conto ct ON c.conto_id = ct.conto_id
			WHERE c.conto_id = :contoId
			""", nativeQuery = true)
	List<Carta> findCartaInfoByContoId(@Param("contoId") long contoId);

    /**
     * La query blocca una Carta riferita ad un Conto
     * @param contoId
     * @param numeroCarta
     * @return numero di Carte
     */
	@Modifying
	@Transactional
	@Query(value = """
	        UPDATE carta
	        SET carta_attiva = false
	        WHERE conto_id = :contoId
	          AND carta_numero = :numeroCarta
	        """, nativeQuery = true)
	int bloccaCartaByNumeroConto( @Param("contoId") long contoId, @Param("numeroCarta") String numeroCarta );

}
