package com.greencredit.util;

import lombok.Getter;

/**
 * TipoTransazione è un enum che specifica la tipologia della transazione effettuata
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
public enum TipoTransazione {

    DEPOSITO("Deposito", "+"),
    PRELIEVO("Prelievo", "-"),
    PAGAMENTO("Pagamento", "-"),
    BONIFICO("Bonifico", "-"),
    RIMBORSO("Rimborso", "+"),
    ACCREDITO("Accredito", "+"),
    RIFIUTO("Rifiuto", "N"),
    CANCELLAZIONE("Cancellazione", "N"),
    PAGAMENTO_RITORNATO("Pagamento Ritornato","N"),
    COMMISSIONE("Commissione", "-");

    private final String descrizione;
    private final String stato;

    // Costruttore per inizializzare la descrizione
    TipoTransazione(String descrizione, String stato) {
        this.descrizione = descrizione;
        this.stato =  stato;
    }
}
