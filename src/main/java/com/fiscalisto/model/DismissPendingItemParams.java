// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DismissPendingItemParams: los campos de «Esconder un pendiente».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DismissPendingItemParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * next_month: no aparece hasta el mes que entra («Este mes no»); one_week: por 7 días («Todavía no»).
     * <p>
     * Valores: next_month, one_week.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("until")
    private String until;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public DismissPendingItemParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * next_month: no aparece hasta el mes que entra («Este mes no»); one_week: por 7 días («Todavía no»).
     * <p>
     * Valores: next_month, one_week.
     * <p>
     * Obligatorio.
     */
    public String getUntil() {
        return until;
    }

    public DismissPendingItemParams setUntil(String until) {
        this.until = until;
        return this;
    }
}
