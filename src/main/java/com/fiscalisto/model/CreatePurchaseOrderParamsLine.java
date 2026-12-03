// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePurchaseOrderParamsLine: CreatePurchaseOrderParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePurchaseOrderParamsLine {
    /**
     * El producto (prd_…) de su catálogo.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * Cuánto, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Precio por unidad antes de impuestos, en la moneda de la orden.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * Tasa de IVA: 0.16, 0.08, 0 o exempt. Por omisión, la del producto.
     * <p>
     * Valores: 0, 0.16, 0.08, exempt.
     */
    @JsonProperty("iva_rate")
    private String ivaRate;

    /**
     * Descuento de la línea, en %.
     */
    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    /**
     * IEPS como % del importe. Por omisión, el del producto.
     */
    @JsonProperty("ieps_rate")
    private BigDecimal iepsRate;

    /**
     * IEPS en pesos por unidad (cuota), en vez de ieps_rate.
     */
    @JsonProperty("ieps_quota")
    private BigDecimal iepsQuota;

    /**
     * El código del proveedor para el producto (su NoIdentificacion).
     */
    @JsonProperty("supplier_code")
    private String supplierCode;

    /**
     * El producto (prd_…) de su catálogo.
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public CreatePurchaseOrderParamsLine setProduct(String product) {
        this.product = product;
        return this;
    }

    /**
     * Cuánto, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreatePurchaseOrderParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Precio por unidad antes de impuestos, en la moneda de la orden.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public CreatePurchaseOrderParamsLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParamsLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }

    /**
     * Tasa de IVA: 0.16, 0.08, 0 o exempt. Por omisión, la del producto.
     * <p>
     * Valores: 0, 0.16, 0.08, exempt.
     */
    public String getIvaRate() {
        return ivaRate;
    }

    public CreatePurchaseOrderParamsLine setIvaRate(String ivaRate) {
        this.ivaRate = ivaRate;
        return this;
    }

    /**
     * Descuento de la línea, en %.
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public CreatePurchaseOrderParamsLine setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParamsLine setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * IEPS como % del importe. Por omisión, el del producto.
     */
    public BigDecimal getIepsRate() {
        return iepsRate;
    }

    public CreatePurchaseOrderParamsLine setIepsRate(BigDecimal iepsRate) {
        this.iepsRate = iepsRate;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParamsLine setIepsRate(double iepsRate) {
        return setIepsRate(BigDecimal.valueOf(iepsRate));
    }

    /**
     * IEPS en pesos por unidad (cuota), en vez de ieps_rate.
     */
    public BigDecimal getIepsQuota() {
        return iepsQuota;
    }

    public CreatePurchaseOrderParamsLine setIepsQuota(BigDecimal iepsQuota) {
        this.iepsQuota = iepsQuota;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParamsLine setIepsQuota(double iepsQuota) {
        return setIepsQuota(BigDecimal.valueOf(iepsQuota));
    }

    /**
     * El código del proveedor para el producto (su NoIdentificacion).
     */
    public String getSupplierCode() {
        return supplierCode;
    }

    public CreatePurchaseOrderParamsLine setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
        return this;
    }
}
