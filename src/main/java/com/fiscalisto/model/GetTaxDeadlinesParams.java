// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * GetTaxDeadlinesParams: los campos de «Ver el calendario fiscal».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetTaxDeadlinesParams {
    /**
     * true: solo las que no se han presentado.
     * <p>
     * Valores: true, false.
     */
    @JsonProperty("pending")
    private String pending;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * true: solo las que no se han presentado.
     * <p>
     * Valores: true, false.
     */
    public String getPending() {
        return pending;
    }

    public GetTaxDeadlinesParams setPending(String pending) {
        this.pending = pending;
        return this;
    }

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public GetTaxDeadlinesParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }
}
