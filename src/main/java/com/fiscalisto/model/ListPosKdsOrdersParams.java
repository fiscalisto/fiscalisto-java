// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListPosKdsOrdersParams: los campos de «Listar comandas activas en cocina y barra (KDS)».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListPosKdsOrdersParams {
    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Estación: `all`, `cocina` o `barra`. Por omisión `all`.
     * <p>
     * Valores: all, cocina, barra.
     */
    @JsonProperty("station")
    private String station;

    /**
     * Si es `true`, incluye comandas entregadas recientemente.
     */
    @JsonProperty("include_bumped")
    private Boolean includeBumped;

    /**
     * Cuántos registros devolver, de 1 a 100. Por omisión 25.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * Creados desde, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[gte]")
    private String createdGte;

    /**
     * Creados después de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[gt]")
    private String createdGt;

    /**
     * Creados hasta, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[lte]")
    private String createdLte;

    /**
     * Creados antes de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[lt]")
    private String createdLt;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListPosKdsOrdersParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Estación: `all`, `cocina` o `barra`. Por omisión `all`.
     * <p>
     * Valores: all, cocina, barra.
     */
    public String getStation() {
        return station;
    }

    public ListPosKdsOrdersParams setStation(String station) {
        this.station = station;
        return this;
    }

    /**
     * Si es `true`, incluye comandas entregadas recientemente.
     */
    public Boolean getIncludeBumped() {
        return includeBumped;
    }

    public ListPosKdsOrdersParams setIncludeBumped(Boolean includeBumped) {
        this.includeBumped = includeBumped;
        return this;
    }

    /**
     * Cuántos registros devolver, de 1 a 100. Por omisión 25.
     */
    public Long getLimit() {
        return limit;
    }

    public ListPosKdsOrdersParams setLimit(Long limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public ListPosKdsOrdersParams setLimit(long limit) {
        return setLimit(Long.valueOf(limit));
    }

    /**
     * Creados desde, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedGte() {
        return createdGte;
    }

    public ListPosKdsOrdersParams setCreatedGte(String createdGte) {
        this.createdGte = createdGte;
        return this;
    }

    /**
     * Creados después de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedGt() {
        return createdGt;
    }

    public ListPosKdsOrdersParams setCreatedGt(String createdGt) {
        this.createdGt = createdGt;
        return this;
    }

    /**
     * Creados hasta, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedLte() {
        return createdLte;
    }

    public ListPosKdsOrdersParams setCreatedLte(String createdLte) {
        this.createdLte = createdLte;
        return this;
    }

    /**
     * Creados antes de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedLt() {
        return createdLt;
    }

    public ListPosKdsOrdersParams setCreatedLt(String createdLt) {
        this.createdLt = createdLt;
        return this;
    }
}
