// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ImssMovementIdseSubmission: ImssMovementIdseSubmission.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImssMovementIdseSubmission {
    /**
     * sending: se está subiendo; sent: el IDSE lo recibió en un lote y falta su resultado; unconfirmed: no se supo si llegó (la app lo busca en los lotes del IDSE).
     * <p>
     * Valores: sending, sent, unconfirmed.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El número de lote del IDSE.
     */
    @JsonProperty("lote")
    private String lote;

    /**
     * sending: se está subiendo; sent: el IDSE lo recibió en un lote y falta su resultado; unconfirmed: no se supo si llegó (la app lo busca en los lotes del IDSE).
     * <p>
     * Valores: sending, sent, unconfirmed.
     */
    public String getStatus() {
        return status;
    }

    public ImssMovementIdseSubmission setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El número de lote del IDSE.
     */
    public String getLote() {
        return lote;
    }

    public ImssMovementIdseSubmission setLote(String lote) {
        this.lote = lote;
        return this;
    }
}
