// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * PurchaseScheduleLine: PurchaseScheduleLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseScheduleLine {
    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * Su nombre.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Cuánto se pide.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Su precio, si se dio. null también sin inventario:costos.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public PurchaseScheduleLine setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PurchaseScheduleLine setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public PurchaseScheduleLine setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * Su nombre.
     */
    public String getDescription() {
        return description;
    }

    public PurchaseScheduleLine setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Cuánto se pide.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public PurchaseScheduleLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public PurchaseScheduleLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Su precio, si se dio. null también sin inventario:costos.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public PurchaseScheduleLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public PurchaseScheduleLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }
}
