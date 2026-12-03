// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * IdseEmisionDifferenceInfonavitImss: IdseEmisionDifferenceInfonavitImss.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionDifferenceInfonavitImss {
    /**
     * Número de crédito Infonavit en la EBA.
     */
    @JsonProperty("credit_number")
    private String creditNumber;

    /**
     * Tipo de descuento en la EBA (porcentaje, cuota fija o VSM).
     */
    @JsonProperty("discount_type")
    private String discountType;

    /**
     * Valor o factor de descuento en la EBA.
     */
    @JsonProperty("discount_value")
    private BigDecimal discountValue;

    /**
     * Amortización cobrada en el bimestre por la EBA.
     */
    @JsonProperty("amortization")
    private BigDecimal amortization;

    /**
     * Número de crédito Infonavit en la EBA.
     */
    public String getCreditNumber() {
        return creditNumber;
    }

    public IdseEmisionDifferenceInfonavitImss setCreditNumber(String creditNumber) {
        this.creditNumber = creditNumber;
        return this;
    }

    /**
     * Tipo de descuento en la EBA (porcentaje, cuota fija o VSM).
     */
    public String getDiscountType() {
        return discountType;
    }

    public IdseEmisionDifferenceInfonavitImss setDiscountType(String discountType) {
        this.discountType = discountType;
        return this;
    }

    /**
     * Valor o factor de descuento en la EBA.
     */
    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public IdseEmisionDifferenceInfonavitImss setDiscountValue(BigDecimal discountValue) {
        this.discountValue = discountValue;
        return this;
    }

    @JsonIgnore
    public IdseEmisionDifferenceInfonavitImss setDiscountValue(double discountValue) {
        return setDiscountValue(BigDecimal.valueOf(discountValue));
    }

    /**
     * Amortización cobrada en el bimestre por la EBA.
     */
    public BigDecimal getAmortization() {
        return amortization;
    }

    public IdseEmisionDifferenceInfonavitImss setAmortization(BigDecimal amortization) {
        this.amortization = amortization;
        return this;
    }

    @JsonIgnore
    public IdseEmisionDifferenceInfonavitImss setAmortization(double amortization) {
        return setAmortization(BigDecimal.valueOf(amortization));
    }
}
