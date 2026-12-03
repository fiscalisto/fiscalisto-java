// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * PurchaseOrderLine: PurchaseOrderLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderLine {
    /**
     * La línea (pol_…), para recibirla.
     */
    @JsonProperty("id")
    private String id;

    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * El nombre del producto.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Su SKU.
     */
    @JsonProperty("sku")
    private String sku;

    /**
     * Lo pedido, en la unidad del producto.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Precio por unidad antes de impuestos, en la moneda de la orden.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * Su tasa de IVA.
     * <p>
     * Valores: 0, 0.16, 0.08, exempt.
     */
    @JsonProperty("iva_rate")
    private String ivaRate;

    /**
     * Su descuento, en %.
     */
    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    /**
     * Su IEPS como % del importe.
     */
    @JsonProperty("ieps_rate")
    private BigDecimal iepsRate;

    /**
     * Su IEPS en pesos por unidad.
     */
    @JsonProperty("ieps_quota")
    private BigDecimal iepsQuota;

    /**
     * El código del proveedor.
     */
    @JsonProperty("supplier_code")
    private String supplierCode;

    /**
     * Lo que el proveedor dijo que puede mandar, en su página; null si no ha dicho.
     */
    @JsonProperty("quantity_confirmed")
    private BigDecimal quantityConfirmed;

    /**
     * Lo que ha llegado.
     */
    @JsonProperty("quantity_received")
    private BigDecimal quantityReceived;

    /**
     * Lo que ha facturado el proveedor.
     */
    @JsonProperty("quantity_invoiced")
    private BigDecimal quantityInvoiced;

    /**
     * Lo que falta por llegar.
     */
    @JsonProperty("quantity_pending")
    private BigDecimal quantityPending;

    /**
     * La línea (pol_…), para recibirla.
     */
    public String getId() {
        return id;
    }

    public PurchaseOrderLine setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public PurchaseOrderLine setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PurchaseOrderLine setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public PurchaseOrderLine setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * El nombre del producto.
     */
    public String getDescription() {
        return description;
    }

    public PurchaseOrderLine setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Su SKU.
     */
    public String getSku() {
        return sku;
    }

    public PurchaseOrderLine setSku(String sku) {
        this.sku = sku;
        return this;
    }

    /**
     * Lo pedido, en la unidad del producto.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public PurchaseOrderLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Precio por unidad antes de impuestos, en la moneda de la orden.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public PurchaseOrderLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }

    /**
     * Su tasa de IVA.
     * <p>
     * Valores: 0, 0.16, 0.08, exempt.
     */
    public String getIvaRate() {
        return ivaRate;
    }

    public PurchaseOrderLine setIvaRate(String ivaRate) {
        this.ivaRate = ivaRate;
        return this;
    }

    /**
     * Su descuento, en %.
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public PurchaseOrderLine setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * Su IEPS como % del importe.
     */
    public BigDecimal getIepsRate() {
        return iepsRate;
    }

    public PurchaseOrderLine setIepsRate(BigDecimal iepsRate) {
        this.iepsRate = iepsRate;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setIepsRate(double iepsRate) {
        return setIepsRate(BigDecimal.valueOf(iepsRate));
    }

    /**
     * Su IEPS en pesos por unidad.
     */
    public BigDecimal getIepsQuota() {
        return iepsQuota;
    }

    public PurchaseOrderLine setIepsQuota(BigDecimal iepsQuota) {
        this.iepsQuota = iepsQuota;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setIepsQuota(double iepsQuota) {
        return setIepsQuota(BigDecimal.valueOf(iepsQuota));
    }

    /**
     * El código del proveedor.
     */
    public String getSupplierCode() {
        return supplierCode;
    }

    public PurchaseOrderLine setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
        return this;
    }

    /**
     * Lo que el proveedor dijo que puede mandar, en su página; null si no ha dicho.
     */
    public BigDecimal getQuantityConfirmed() {
        return quantityConfirmed;
    }

    public PurchaseOrderLine setQuantityConfirmed(BigDecimal quantityConfirmed) {
        this.quantityConfirmed = quantityConfirmed;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setQuantityConfirmed(double quantityConfirmed) {
        return setQuantityConfirmed(BigDecimal.valueOf(quantityConfirmed));
    }

    /**
     * Lo que ha llegado.
     */
    public BigDecimal getQuantityReceived() {
        return quantityReceived;
    }

    public PurchaseOrderLine setQuantityReceived(BigDecimal quantityReceived) {
        this.quantityReceived = quantityReceived;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setQuantityReceived(double quantityReceived) {
        return setQuantityReceived(BigDecimal.valueOf(quantityReceived));
    }

    /**
     * Lo que ha facturado el proveedor.
     */
    public BigDecimal getQuantityInvoiced() {
        return quantityInvoiced;
    }

    public PurchaseOrderLine setQuantityInvoiced(BigDecimal quantityInvoiced) {
        this.quantityInvoiced = quantityInvoiced;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setQuantityInvoiced(double quantityInvoiced) {
        return setQuantityInvoiced(BigDecimal.valueOf(quantityInvoiced));
    }

    /**
     * Lo que falta por llegar.
     */
    public BigDecimal getQuantityPending() {
        return quantityPending;
    }

    public PurchaseOrderLine setQuantityPending(BigDecimal quantityPending) {
        this.quantityPending = quantityPending;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLine setQuantityPending(double quantityPending) {
        return setQuantityPending(BigDecimal.valueOf(quantityPending));
    }
}
