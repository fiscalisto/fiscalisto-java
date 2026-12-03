// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * SupplierPriceRequestLine: SupplierPriceRequestLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierPriceRequestLine {
    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * Su nombre cuando se propuso.
     */
    @JsonProperty("description")
    private String description;

    /**
     * El código del proveedor.
     */
    @JsonProperty("supplier_code")
    private String supplierCode;

    /**
     * El precio que tenía.
     */
    @JsonProperty("previous_price")
    private BigDecimal previousPrice;

    /**
     * El que propone.
     */
    @JsonProperty("price")
    private BigDecimal price;

    /**
     * Cuánto cambia, en %.
     */
    @JsonProperty("change_percent")
    private BigDecimal changePercent;

    /**
     * Cómo quedó este producto.
     * <p>
     * Valores: pending, approved, rejected, withdrawn.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public SupplierPriceRequestLine setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public SupplierPriceRequestLine setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public SupplierPriceRequestLine setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * Su nombre cuando se propuso.
     */
    public String getDescription() {
        return description;
    }

    public SupplierPriceRequestLine setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * El código del proveedor.
     */
    public String getSupplierCode() {
        return supplierCode;
    }

    public SupplierPriceRequestLine setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
        return this;
    }

    /**
     * El precio que tenía.
     */
    public BigDecimal getPreviousPrice() {
        return previousPrice;
    }

    public SupplierPriceRequestLine setPreviousPrice(BigDecimal previousPrice) {
        this.previousPrice = previousPrice;
        return this;
    }

    @JsonIgnore
    public SupplierPriceRequestLine setPreviousPrice(double previousPrice) {
        return setPreviousPrice(BigDecimal.valueOf(previousPrice));
    }

    /**
     * El que propone.
     */
    public BigDecimal getPrice() {
        return price;
    }

    public SupplierPriceRequestLine setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    @JsonIgnore
    public SupplierPriceRequestLine setPrice(double price) {
        return setPrice(BigDecimal.valueOf(price));
    }

    /**
     * Cuánto cambia, en %.
     */
    public BigDecimal getChangePercent() {
        return changePercent;
    }

    public SupplierPriceRequestLine setChangePercent(BigDecimal changePercent) {
        this.changePercent = changePercent;
        return this;
    }

    @JsonIgnore
    public SupplierPriceRequestLine setChangePercent(double changePercent) {
        return setChangePercent(BigDecimal.valueOf(changePercent));
    }

    /**
     * Cómo quedó este producto.
     * <p>
     * Valores: pending, approved, rejected, withdrawn.
     */
    public String getStatus() {
        return status;
    }

    public SupplierPriceRequestLine setStatus(String status) {
        this.status = status;
        return this;
    }
}
