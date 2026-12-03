// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * IdseEmisionDifferenceInfonavitPayroll: IdseEmisionDifferenceInfonavitPayroll.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionDifferenceInfonavitPayroll {
    /**
     * Número de crédito Infonavit configurado en la nómina.
     */
    @JsonProperty("credit_number")
    private String creditNumber;

    /**
     * Medio en que va esa cantidad (CvesTransporte), c_CveTransporte.
     */
    @JsonProperty("mode")
    private String mode;

    /**
     * Valor de la mercancía (ValorMercancia); obligatorio en transporte aéreo.
     */
    @JsonProperty("value")
    private BigDecimal value;

    /**
     * Número de crédito Infonavit configurado en la nómina.
     */
    public String getCreditNumber() {
        return creditNumber;
    }

    public IdseEmisionDifferenceInfonavitPayroll setCreditNumber(String creditNumber) {
        this.creditNumber = creditNumber;
        return this;
    }

    /**
     * Medio en que va esa cantidad (CvesTransporte), c_CveTransporte.
     */
    public String getMode() {
        return mode;
    }

    public IdseEmisionDifferenceInfonavitPayroll setMode(String mode) {
        this.mode = mode;
        return this;
    }

    /**
     * Valor de la mercancía (ValorMercancia); obligatorio en transporte aéreo.
     */
    public BigDecimal getValue() {
        return value;
    }

    public IdseEmisionDifferenceInfonavitPayroll setValue(BigDecimal value) {
        this.value = value;
        return this;
    }

    @JsonIgnore
    public IdseEmisionDifferenceInfonavitPayroll setValue(double value) {
        return setValue(BigDecimal.valueOf(value));
    }
}
