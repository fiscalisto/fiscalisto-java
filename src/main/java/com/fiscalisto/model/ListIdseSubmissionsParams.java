// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListIdseSubmissionsParams: los campos de «Listar envíos al IDSE».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListIdseSubmissionsParams {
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
     * Filtrar por estado del envío.
     * <p>
     * Valores: sending, sent, unconfirmed, failed.
     */
    @JsonProperty("status")
    private String status;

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

    public ListIdseSubmissionsParams setLimit(Long limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public ListIdseSubmissionsParams setLimit(long limit) {
        return setLimit(Long.valueOf(limit));
    }

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    public String getStartingAfter() {
        return startingAfter;
    }

    public ListIdseSubmissionsParams setStartingAfter(String startingAfter) {
        this.startingAfter = startingAfter;
        return this;
    }

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListIdseSubmissionsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Filtrar por estado del envío.
     * <p>
     * Valores: sending, sent, unconfirmed, failed.
     */
    public String getStatus() {
        return status;
    }

    public ListIdseSubmissionsParams setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Filtrar por registro patronal ante el IMSS (11 caracteres).
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public ListIdseSubmissionsParams setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }
}
