// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreateOrdersFromRequisitionsParamsLine: CreateOrdersFromRequisitionsParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateOrdersFromRequisitionsParamsLine {
    /**
     * Una línea de esas requisiciones (rql_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("line")
    private String line;

    /**
     * Cuánto pedir. Por omisión, lo que se pidió.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * A quién (su RFC). Por omisión, su proveedor preferido o el último que se lo vendió.
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * Una línea de esas requisiciones (rql_…).
     * <p>
     * Obligatorio.
     */
    public String getLine() {
        return line;
    }

    public CreateOrdersFromRequisitionsParamsLine setLine(String line) {
        this.line = line;
        return this;
    }

    /**
     * Cuánto pedir. Por omisión, lo que se pidió.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreateOrdersFromRequisitionsParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreateOrdersFromRequisitionsParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * A quién (su RFC). Por omisión, su proveedor preferido o el último que se lo vendió.
     */
    public String getSupplier() {
        return supplier;
    }

    public CreateOrdersFromRequisitionsParamsLine setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }
}
