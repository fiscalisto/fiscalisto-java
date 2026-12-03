// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListIdseLotesParams: los campos de «Listar lotes del IDSE».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListIdseLotesParams {
    /**
     * Cuántos por página, de 1 a 100. Por omisión 10.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    @JsonProperty("starting_after")
    private String startingAfter;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Filtrar por estado: sent o processed.
     * <p>
     * Valores: sent, processed.
     */
    @JsonProperty("state")
    private String state;

    /**
     * Filtrar por el número de lote asignado por el IMSS.
     */
    @JsonProperty("lote")
    private String lote;

    /**
     * Filtrar por registro patronal ante el IMSS (11 caracteres).
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Cuántos por página, de 1 a 100. Por omisión 10.
     */
    public Long getLimit() {
        return limit;
    }

    public ListIdseLotesParams setLimit(Long limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public ListIdseLotesParams setLimit(long limit) {
        return setLimit(Long.valueOf(limit));
    }

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    public String getStartingAfter() {
        return startingAfter;
    }

    public ListIdseLotesParams setStartingAfter(String startingAfter) {
        this.startingAfter = startingAfter;
        return this;
    }

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListIdseLotesParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Filtrar por estado: sent o processed.
     * <p>
     * Valores: sent, processed.
     */
    public String getState() {
        return state;
    }

    public ListIdseLotesParams setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * Filtrar por el número de lote asignado por el IMSS.
     */
    public String getLote() {
        return lote;
    }

    public ListIdseLotesParams setLote(String lote) {
        this.lote = lote;
        return this;
    }

    /**
     * Filtrar por registro patronal ante el IMSS (11 caracteres).
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public ListIdseLotesParams setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }
}
