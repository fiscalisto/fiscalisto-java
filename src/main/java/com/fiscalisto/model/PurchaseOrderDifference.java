// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseOrderDifference: Una diferencia abierta entre la factura de un proveedor y su orden de compra: se retiene de su pago hasta que se acepta o llega una nota de crédito.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderDifference {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * La orden (pur_…).
     */
    @JsonProperty("purchase_order")
    private String purchaseOrder;

    /**
     * La factura del portal (spi_…).
     */
    @JsonProperty("supplier_invoice")
    private StringOr<SupplierInvoice> supplierInvoice;

    /**
     * Su folio fiscal.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * La línea de la factura (-1: su total).
     */
    @JsonProperty("line")
    private Long line;

    /**
     * La descripción del concepto facturado.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Qué no coincide: price (más caro), qty (más de lo pedido), not_received, not_ordered, tax, total o anticipo.
     */
    @JsonProperty("kinds")
    private List<String> kinds;

    /**
     * La diferencia en palabras, como la ve la app.
     */
    @JsonProperty("text")
    private String text;

    /**
     * El precio facturado por unidad.
     */
    @JsonProperty("invoiced_price")
    private BigDecimal invoicedPrice;

    /**
     * El de la orden.
     */
    @JsonProperty("agreed_price")
    private BigDecimal agreedPrice;

    /**
     * La diferencia, sin IVA.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * La diferencia con IVA: lo que se retiene del pago.
     */
    @JsonProperty("amount_with_tax")
    private BigDecimal amountWithTax;

    /**
     * La moneda de la factura.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Cuándo se le pidió al proveedor que la corrija.
     */
    @JsonProperty("claimed_at")
    private String claimedAt;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderDifference setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * La orden (pur_…).
     */
    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public PurchaseOrderDifference setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
        return this;
    }

    /**
     * La factura del portal (spi_…).
     */
    public StringOr<SupplierInvoice> getSupplierInvoice() {
        return supplierInvoice;
    }

    public PurchaseOrderDifference setSupplierInvoice(StringOr<SupplierInvoice> supplierInvoice) {
        this.supplierInvoice = supplierInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PurchaseOrderDifference setSupplierInvoice(String id) {
        return setSupplierInvoice(StringOr.<SupplierInvoice>id(id));
    }

    @JsonIgnore
    public PurchaseOrderDifference setSupplierInvoice(SupplierInvoice supplierInvoice) {
        return setSupplierInvoice(StringOr.of(supplierInvoice));
    }

    /**
     * Su folio fiscal.
     */
    public String getUuid() {
        return uuid;
    }

    public PurchaseOrderDifference setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * La línea de la factura (-1: su total).
     */
    public Long getLine() {
        return line;
    }

    public PurchaseOrderDifference setLine(Long line) {
        this.line = line;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderDifference setLine(long line) {
        return setLine(Long.valueOf(line));
    }

    /**
     * La descripción del concepto facturado.
     */
    public String getDescription() {
        return description;
    }

    public PurchaseOrderDifference setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Qué no coincide: price (más caro), qty (más de lo pedido), not_received, not_ordered, tax, total o anticipo.
     */
    public List<String> getKinds() {
        return kinds;
    }

    public PurchaseOrderDifference setKinds(List<String> kinds) {
        this.kinds = kinds;
        return this;
    }

    /**
     * La diferencia en palabras, como la ve la app.
     */
    public String getText() {
        return text;
    }

    public PurchaseOrderDifference setText(String text) {
        this.text = text;
        return this;
    }

    /**
     * El precio facturado por unidad.
     */
    public BigDecimal getInvoicedPrice() {
        return invoicedPrice;
    }

    public PurchaseOrderDifference setInvoicedPrice(BigDecimal invoicedPrice) {
        this.invoicedPrice = invoicedPrice;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderDifference setInvoicedPrice(double invoicedPrice) {
        return setInvoicedPrice(BigDecimal.valueOf(invoicedPrice));
    }

    /**
     * El de la orden.
     */
    public BigDecimal getAgreedPrice() {
        return agreedPrice;
    }

    public PurchaseOrderDifference setAgreedPrice(BigDecimal agreedPrice) {
        this.agreedPrice = agreedPrice;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderDifference setAgreedPrice(double agreedPrice) {
        return setAgreedPrice(BigDecimal.valueOf(agreedPrice));
    }

    /**
     * La diferencia, sin IVA.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PurchaseOrderDifference setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderDifference setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * La diferencia con IVA: lo que se retiene del pago.
     */
    public BigDecimal getAmountWithTax() {
        return amountWithTax;
    }

    public PurchaseOrderDifference setAmountWithTax(BigDecimal amountWithTax) {
        this.amountWithTax = amountWithTax;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderDifference setAmountWithTax(double amountWithTax) {
        return setAmountWithTax(BigDecimal.valueOf(amountWithTax));
    }

    /**
     * La moneda de la factura.
     */
    public String getCurrency() {
        return currency;
    }

    public PurchaseOrderDifference setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Cuándo se le pidió al proveedor que la corrija.
     */
    public String getClaimedAt() {
        return claimedAt;
    }

    public PurchaseOrderDifference setClaimedAt(String claimedAt) {
        this.claimedAt = claimedAt;
        return this;
    }
}
