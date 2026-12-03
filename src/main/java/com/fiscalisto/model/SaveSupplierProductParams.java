// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * SaveSupplierProductParams: los campos de «Guardar un producto de un proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SaveSupplierProductParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El proveedor (su RFC).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * El producto (prd_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * El código del proveedor para el producto.
     */
    @JsonProperty("supplier_code")
    private String supplierCode;

    /**
     * Su precio por unidad sin impuestos; el anterior queda en previous_price.
     */
    @JsonProperty("price")
    private BigDecimal price;

    /**
     * Lo mínimo que vende.
     */
    @JsonProperty("min_quantity")
    private BigDecimal minQuantity;

    /**
     * En cuántos días entrega.
     */
    @JsonProperty("lead_days")
    private Long leadDays;

    /**
     * true: es a quien se le compra este producto (Por surtir y requisiciones lo eligen primero).
     */
    @JsonProperty("preferred")
    private Boolean preferred;

    /**
     * El descuento que da, en %.
     */
    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    /**
     * Su IEPS como % del precio.
     */
    @JsonProperty("ieps_rate")
    private BigDecimal iepsRate;

    /**
     * Su IEPS en pesos por unidad (cuota).
     */
    @JsonProperty("ieps_quota")
    private BigDecimal iepsQuota;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public SaveSupplierProductParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El proveedor (su RFC).
     * <p>
     * Obligatorio.
     */
    public String getSupplier() {
        return supplier;
    }

    public SaveSupplierProductParams setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El producto (prd_…).
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public SaveSupplierProductParams setProduct(String product) {
        this.product = product;
        return this;
    }

    /**
     * El código del proveedor para el producto.
     */
    public String getSupplierCode() {
        return supplierCode;
    }

    public SaveSupplierProductParams setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
        return this;
    }

    /**
     * Su precio por unidad sin impuestos; el anterior queda en previous_price.
     */
    public BigDecimal getPrice() {
        return price;
    }

    public SaveSupplierProductParams setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    @JsonIgnore
    public SaveSupplierProductParams setPrice(double price) {
        return setPrice(BigDecimal.valueOf(price));
    }

    /**
     * Lo mínimo que vende.
     */
    public BigDecimal getMinQuantity() {
        return minQuantity;
    }

    public SaveSupplierProductParams setMinQuantity(BigDecimal minQuantity) {
        this.minQuantity = minQuantity;
        return this;
    }

    @JsonIgnore
    public SaveSupplierProductParams setMinQuantity(double minQuantity) {
        return setMinQuantity(BigDecimal.valueOf(minQuantity));
    }

    /**
     * En cuántos días entrega.
     */
    public Long getLeadDays() {
        return leadDays;
    }

    public SaveSupplierProductParams setLeadDays(Long leadDays) {
        this.leadDays = leadDays;
        return this;
    }

    @JsonIgnore
    public SaveSupplierProductParams setLeadDays(long leadDays) {
        return setLeadDays(Long.valueOf(leadDays));
    }

    /**
     * true: es a quien se le compra este producto (Por surtir y requisiciones lo eligen primero).
     */
    public Boolean getPreferred() {
        return preferred;
    }

    public SaveSupplierProductParams setPreferred(Boolean preferred) {
        this.preferred = preferred;
        return this;
    }

    /**
     * El descuento que da, en %.
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public SaveSupplierProductParams setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public SaveSupplierProductParams setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * Su IEPS como % del precio.
     */
    public BigDecimal getIepsRate() {
        return iepsRate;
    }

    public SaveSupplierProductParams setIepsRate(BigDecimal iepsRate) {
        this.iepsRate = iepsRate;
        return this;
    }

    @JsonIgnore
    public SaveSupplierProductParams setIepsRate(double iepsRate) {
        return setIepsRate(BigDecimal.valueOf(iepsRate));
    }

    /**
     * Su IEPS en pesos por unidad (cuota).
     */
    public BigDecimal getIepsQuota() {
        return iepsQuota;
    }

    public SaveSupplierProductParams setIepsQuota(BigDecimal iepsQuota) {
        this.iepsQuota = iepsQuota;
        return this;
    }

    @JsonIgnore
    public SaveSupplierProductParams setIepsQuota(double iepsQuota) {
        return setIepsQuota(BigDecimal.valueOf(iepsQuota));
    }
}
