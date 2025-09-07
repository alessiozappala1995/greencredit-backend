package com.greencredit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.greencredit.model.Notifica;

@Repository
public interface NotificaRepository extends JpaRepository<Notifica, Long>{

    /**
     * La query restituisce una lista di notifiche associati a un conto
     * @param contoNumero
     * @return List<Notifica>
     */
	@Query(value = "SELECT n.* "
			+ "FROM notifica n "
			+ "JOIN conto c ON n.conto_id = c.conto_id "
	        + "WHERE c.conto_numero = :conto_numero "
	        + "ORDER BY n.notifica_data DESC",nativeQuery = true)
	List<Notifica> findNotificheByNumeroConto(@Param("conto_numero") String contoNumero);
}
