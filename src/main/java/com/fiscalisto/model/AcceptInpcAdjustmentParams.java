// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * AcceptInpcAdjustmentParams: los campos de «Aceptar un ajuste por INPC».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AcceptInpcAdjustmentParams {
    /**
     * El factor de actualización a usar (por ejemplo 1.0421), si falta el INPC o se acordó otro.
     */
    @JsonProperty("factor")
    private BigDecimal factor;

    /**
     * O el importe nuevo antes de impuestos, como «Cambiar…» en la app.
     */
    @JsonProperty("new_amount")
    private BigDecimal newAmount;

    /**
     * El factor de actualización a usar (por ejemplo 1.0421), si falta el INPC o se acordó otro.
     */
    public BigDecimal getFactor() {
        return factor;
    }

    public AcceptInpcAdjustmentParams setFactor(BigDecimal factor) {
        this.factor = factor;
        return this;
    }

    @JsonIgnore
    public AcceptInpcAdjustmentParams setFactor(double factor) {
        return setFactor(BigDecimal.valueOf(factor));
    }

    /**
     * O el importe nuevo antes de impuestos, como «Cambiar…» en la app.
     */
    public BigDecimal getNewAmount() {
        return newAmount;
    }

    public AcceptInpcAdjustmentParams setNewAmount(BigDecimal newAmount) {
        this.newAmount = newAmount;
        return this;
    }

    @JsonIgnore
    public AcceptInpcAdjustmentParams setNewAmount(double newAmount) {
        return setNewAmount(BigDecimal.valueOf(newAmount));
    }
}
