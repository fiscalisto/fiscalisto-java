// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePosSaleParamsGlobalDiscount: Descuento a toda la venta, si la caja lo permite.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosSaleParamsGlobalDiscount {
    /**
     * `percent` (porcentaje) o `amount` (pesos).
     * <p>
     * Valores: percent, amount.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * El descuento.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("value")
    private BigDecimal value;

    /**
     * `percent` (porcentaje) o `amount` (pesos).
     * <p>
     * Valores: percent, amount.
     * <p>
     * Obligatorio.
     */
    public String getKind() {
        return kind;
    }

    public CreatePosSaleParamsGlobalDiscount setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * El descuento.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getValue() {
        return value;
    }

    public CreatePosSaleParamsGlobalDiscount setValue(BigDecimal value) {
        this.value = value;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParamsGlobalDiscount setValue(double value) {
        return setValue(BigDecimal.valueOf(value));
    }
}
