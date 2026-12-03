// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdatePurchaseScheduleParamsLine: UpdatePurchaseScheduleParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatePurchaseScheduleParamsLine {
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

    public UpdatePurchaseScheduleParamsLine setProduct(String product) {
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

    public UpdatePurchaseScheduleParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseScheduleParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Su precio, si el proveedor aún no tiene uno.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public UpdatePurchaseScheduleParamsLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseScheduleParamsLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }
}
