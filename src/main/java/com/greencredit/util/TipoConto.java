package com.greencredit.util;

import lombok.Getter;

/**
 * TipoConto è un enum che specifica la tipologia del conto utilizzato
 * @author Alessio Zappalà
 * @version 1.0
 */
@Getter
public enum TipoConto {

	CONTO_CORRENTE("Conto Corrente"),
    CONTO_RISPARMIO("Conto di Risparmio"),
    CONTO_DEPOSITO("Conto Deposito"),
    CONTO_CORRENTE_STUDENTI("Conto Corrente per Studenti"),
    CONTO_CARTA_PREPAGATA("Conto Carta Prepagata"),
    CONTO_PENSIONE("Conto Pensione"),
    CONTO_INVESTIMENTO("Conto di Investimento");
	
	private final String descrizione;
	
	TipoConto(String descrizione) {
        this.descrizione = descrizione;
    }

}
