// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Map;

/**
 * ClosePosSessionParams: los campos de «Cerrar un turno (corte de caja)».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClosePosSessionParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El efectivo contado en el cajón al cerrar (arqueo), en pesos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("counted_cash")
    private BigDecimal countedCash;

    /**
     * Opcional: cuántas piezas de cada denominación («500», «0.50»…); si la manda, el efectivo contado es su suma.
     */
    @JsonProperty("denominations")
    private Map<String, Object> denominations;

    /**
     * Por qué no cuadró, si hay sobrante o faltante.
     */
    @JsonProperty("variance_reason")
    private String varianceReason;

    /**
     * Nota del corte.
     */
    @JsonProperty("notes")
    private String notes;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public ClosePosSessionParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El efectivo contado en el cajón al cerrar (arqueo), en pesos.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getCountedCash() {
        return countedCash;
    }

    public ClosePosSessionParams setCountedCash(BigDecimal countedCash) {
        this.countedCash = countedCash;
        return this;
    }

    @JsonIgnore
    public ClosePosSessionParams setCountedCash(double countedCash) {
        return setCountedCash(BigDecimal.valueOf(countedCash));
    }

    /**
     * Opcional: cuántas piezas de cada denominación («500», «0.50»…); si la manda, el efectivo contado es su suma.
     */
    public Map<String, Object> getDenominations() {
        return denominations;
    }

    public ClosePosSessionParams setDenominations(Map<String, Object> denominations) {
        this.denominations = denominations;
        return this;
    }

    /**
     * Por qué no cuadró, si hay sobrante o faltante.
     */
    public String getVarianceReason() {
        return varianceReason;
    }

    public ClosePosSessionParams setVarianceReason(String varianceReason) {
        this.varianceReason = varianceReason;
        return this;
    }

    /**
     * Nota del corte.
     */
    public String getNotes() {
        return notes;
    }

    public ClosePosSessionParams setNotes(String notes) {
        this.notes = notes;
        return this;
    }
}
