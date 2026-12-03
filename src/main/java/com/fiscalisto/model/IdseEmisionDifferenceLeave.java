// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * IdseEmisionDifferenceLeave: IdseEmisionDifferenceLeave.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionDifferenceLeave {
    /**
     * Días de incapacidad en recibos timbrados.
     */
    @JsonProperty("disability_days")
    private BigDecimal disabilityDays;

    /**
     * Días de faltas en recibos timbrados.
     */
    @JsonProperty("absence_days")
    private BigDecimal absenceDays;

    /**
     * Días de ausentismo o incapacidad que reportó la EMA.
     */
    @JsonProperty("imss_days")
    private BigDecimal imssDays;

    /**
     * Días de incapacidad en recibos timbrados.
     */
    public BigDecimal getDisabilityDays() {
        return disabilityDays;
    }

    public IdseEmisionDifferenceLeave setDisabilityDays(BigDecimal disabilityDays) {
        this.disabilityDays = disabilityDays;
        return this;
    }

    @JsonIgnore
    public IdseEmisionDifferenceLeave setDisabilityDays(double disabilityDays) {
        return setDisabilityDays(BigDecimal.valueOf(disabilityDays));
    }

    /**
     * Días de faltas en recibos timbrados.
     */
    public BigDecimal getAbsenceDays() {
        return absenceDays;
    }

    public IdseEmisionDifferenceLeave setAbsenceDays(BigDecimal absenceDays) {
        this.absenceDays = absenceDays;
        return this;
    }

    @JsonIgnore
    public IdseEmisionDifferenceLeave setAbsenceDays(double absenceDays) {
        return setAbsenceDays(BigDecimal.valueOf(absenceDays));
    }

    /**
     * Días de ausentismo o incapacidad que reportó la EMA.
     */
    public BigDecimal getImssDays() {
        return imssDays;
    }

    public IdseEmisionDifferenceLeave setImssDays(BigDecimal imssDays) {
        this.imssDays = imssDays;
        return this;
    }

    @JsonIgnore
    public IdseEmisionDifferenceLeave setImssDays(double imssDays) {
        return setImssDays(BigDecimal.valueOf(imssDays));
    }
}
