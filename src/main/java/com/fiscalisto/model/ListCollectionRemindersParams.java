// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListCollectionRemindersParams: los campos de «Listar recordatorios de cobro».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListCollectionRemindersParams {
    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * upcoming (por omisión) o not_sent.
     * <p>
     * Valores: upcoming, not_sent.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListCollectionRemindersParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * upcoming (por omisión) o not_sent.
     * <p>
     * Valores: upcoming, not_sent.
     */
    public String getStatus() {
        return status;
    }

    public ListCollectionRemindersParams setStatus(String status) {
        this.status = status;
        return this;
    }
}
