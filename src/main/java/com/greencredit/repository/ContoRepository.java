package com.greencredit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.greencredit.model.Conto;
import com.greencredit.model.Transazione;
import com.greencredit.model.Utente;

import jakarta.persistence.QueryHint;

@Repository
public interface ContoRepository extends JpaRepository<Conto, Long> {

    /**
     * La query torna il conteggio degli utenti distinti associati al conto
     * @param contoId
     * @return Numero Utenti
     */
	@Query(value = "SELECT COUNT(DISTINCT u.\"utente_id\") FROM \"utente\" u "
			+ "JOIN \"conto_utente\" cu ON u.\"utente_id\" = cu.\"utente_id\" "
			+ "JOIN \"conto\" c ON cu.\"conto_id\" = c.\"conto_id\" "
			+ "WHERE c.\"conto_id\" = :contoId", nativeQuery = true)
	Long countUtentiByContoId(long contoId);

    /**
     * La query torna tutte le transazioni di tipo specificato associate al conto
     * @param contoId
     * @param tipo
     * @return List<Transazione>
     */
	@Query("SELECT t FROM Transazione t " + "JOIN t.contoAssociato c " + "WHERE c.id = :contoId "
			+ "AND t.tipo = :tipo")
	List<Transazione> findTransazioniByContoIdAndTipo(@Param("contoId") Long contoId, @Param("tipo") String tipo);

    /**
     * La query cerca il conto corrispondente al numero di conto specificato
     * @param contoNumero
     * @return Conto
     */
	@Query(value = "SELECT * FROM Conto WHERE conto_numero = :contonumero", nativeQuery = true)
	@QueryHints({ @QueryHint(name = "org.hibernate.readOnly", value = "true") })
	Conto findContoByNumero(@Param("contonumero") String contoNumero);

    /**
     * La query cerca il conto corrispondente all' iban di conto specificato
     * @param iban
     * @return Conto
     */
	@Query(value = "SELECT * FROM Conto WHERE conto_numero = :iban", nativeQuery = true)
	@QueryHints({ @QueryHint(name = "org.hibernate.readOnly", value = "true") })
	Conto findcontoByIban(@Param("iban") String iban);

    /**
     * La query restituisce una lista di utenti associati a un conto ( Filtrando i risultati )
     * @param contoNumero
     * @return List<Utente>
     */
	@Query(value = "SELECT u.*, c.* " + "FROM conto_utente t " + "JOIN conto c ON t.conto_id = c.conto_id "
			+ "JOIN utente u ON t.utente_id = u.utente_id " + "WHERE c.conto_numero = :contonumero", nativeQuery = true)
	List<Utente> findUtentiByNumeroConto(@Param("contonumero") String contoNumero);

    /**
     *  La query restituisce il saldo aggiornato dopo una transazione
     * @param contoId
     * @param nuovoSaldo
     */
	@Modifying
	@Transactional
	@Query("UPDATE Conto c SET c.saldo = :nuovoSaldo WHERE c.id = :contoId")
	void aggiornaSaldo(long contoId, double nuovoSaldo);

    /**
     * La query blocca il Conto
     * @param numeroConto
     * @return String OK
     */
    @Modifying
    @Transactional
    @Query("UPDATE Conto SET attivo = false WHERE numero = :numeroConto")
    Integer bloccaConto(String numeroConto);

}
