// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePurchaseScheduleParamsLine: CreatePurchaseScheduleParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePurchaseScheduleParamsLine {
    /**
     * El producto (prd_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * Cuánto se pide cada vez.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Su precio, si el proveedor aún no tiene uno.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * El producto (prd_…).
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public CreatePurchaseScheduleParamsLine setProduct(String product) {
        this.product = product;
        return this;
    }

    /**
     * Cuánto se pide cada vez.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreatePurchaseScheduleParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseScheduleParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Su precio, si el proveedor aún no tiene uno.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public CreatePurchaseScheduleParamsLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseScheduleParamsLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }
}
