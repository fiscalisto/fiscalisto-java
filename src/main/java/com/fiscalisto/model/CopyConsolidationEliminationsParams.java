// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CopyConsolidationEliminationsParams: los campos de «Copiar las eliminaciones del mes anterior».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CopyConsolidationEliminationsParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El mes que recibe las eliminaciones del anterior (AAAA-MM).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("month")
    private String month;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CopyConsolidationEliminationsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El mes que recibe las eliminaciones del anterior (AAAA-MM).
     * <p>
     * Obligatorio.
     */
    public String getMonth() {
        return month;
    }

    public CopyConsolidationEliminationsParams setMonth(String month) {
        this.month = month;
        return this;
    }
}
