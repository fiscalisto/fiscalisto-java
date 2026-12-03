// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * OpenPosSessionParams: los campos de «Abrir un turno de caja».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenPosSessionParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * La caja (GET /v1/pos/registers). Sin ella, la primera caja activa del emisor (se crea «Caja 1» si no tiene ninguna).
     */
    @JsonProperty("register_id")
    private String registerId;

    /**
     * El fondo inicial en efectivo, en pesos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("opening_cash")
    private BigDecimal openingCash;

    /**
     * Nota del turno.
     */
    @JsonProperty("notes")
    private String notes;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public OpenPosSessionParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * La caja (GET /v1/pos/registers). Sin ella, la primera caja activa del emisor (se crea «Caja 1» si no tiene ninguna).
     */
    public String getRegisterId() {
        return registerId;
    }

    public OpenPosSessionParams setRegisterId(String registerId) {
        this.registerId = registerId;
        return this;
    }

    /**
     * El fondo inicial en efectivo, en pesos.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getOpeningCash() {
        return openingCash;
    }

    public OpenPosSessionParams setOpeningCash(BigDecimal openingCash) {
        this.openingCash = openingCash;
        return this;
    }

    @JsonIgnore
    public OpenPosSessionParams setOpeningCash(double openingCash) {
        return setOpeningCash(BigDecimal.valueOf(openingCash));
    }

    /**
     * Nota del turno.
     */
    public String getNotes() {
        return notes;
    }

    public OpenPosSessionParams setNotes(String notes) {
        this.notes = notes;
        return this;
    }
}
