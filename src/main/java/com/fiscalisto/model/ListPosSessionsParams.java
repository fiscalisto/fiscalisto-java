// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListPosSessionsParams: los campos de «Listar turnos y cortes de caja».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListPosSessionsParams {
    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Cuántos turnos devolver, de 1 a 100. Por omisión 25.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListPosSessionsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Cuántos turnos devolver, de 1 a 100. Por omisión 25.
     */
    public Long getLimit() {
        return limit;
    }

    public ListPosSessionsParams setLimit(Long limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public ListPosSessionsParams setLimit(long limit) {
        return setLimit(Long.valueOf(limit));
    }
}
