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
 * SupplierInvoiceDifferences: Cada línea de una factura del portal contra su orden de compra y lo recibido, y lo que se retiene de su pago.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierInvoiceDifferences {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * La factura (spi_…).
     */
    @JsonProperty("supplier_invoice")
    private StringOr<SupplierInvoice> supplierInvoice;

    /**
     * ok: coincide; open: tiene diferencias abiertas; closed: ya se resolvieron; null si no va contra una orden.
     * <p>
     * Valores: ok, open, closed.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El número de su orden (OC-12).
     */
    @JsonProperty("purchase_order_number")
    private String purchaseOrderNumber;

    /**
     * Su moneda.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Su total.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Lo retenido del pago por diferencias, con IVA.
     */
    @JsonProperty("held")
    private BigDecimal held;

    /**
     * Lo de las diferencias abiertas, con IVA.
     */
    @JsonProperty("open")
    private BigDecimal open;

    /**
     * Lo que se paga.
     */
    @JsonProperty("payable")
    private BigDecimal payable;

    /**
     * Cada línea contra su orden y lo recibido.
     */
    @JsonProperty("lines")
    private List<SupplierInvoiceDifferencesLine> lines;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public SupplierInvoiceDifferences setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * La factura (spi_…).
     */
    public StringOr<SupplierInvoice> getSupplierInvoice() {
        return supplierInvoice;
    }

    public SupplierInvoiceDifferences setSupplierInvoice(StringOr<SupplierInvoice> supplierInvoice) {
        this.supplierInvoice = supplierInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public SupplierInvoiceDifferences setSupplierInvoice(String id) {
        return setSupplierInvoice(StringOr.<SupplierInvoice>id(id));
    }

    @JsonIgnore
    public SupplierInvoiceDifferences setSupplierInvoice(SupplierInvoice supplierInvoice) {
        return setSupplierInvoice(StringOr.of(supplierInvoice));
    }

    /**
     * ok: coincide; open: tiene diferencias abiertas; closed: ya se resolvieron; null si no va contra una orden.
     * <p>
     * Valores: ok, open, closed.
     */
    public String getStatus() {
        return status;
    }

    public SupplierInvoiceDifferences setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El número de su orden (OC-12).
     */
    public String getPurchaseOrderNumber() {
        return purchaseOrderNumber;
    }

    public SupplierInvoiceDifferences setPurchaseOrderNumber(String purchaseOrderNumber) {
        this.purchaseOrderNumber = purchaseOrderNumber;
        return this;
    }

    /**
     * Su moneda.
     */
    public String getCurrency() {
        return currency;
    }

    public SupplierInvoiceDifferences setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Su total.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public SupplierInvoiceDifferences setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferences setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Lo retenido del pago por diferencias, con IVA.
     */
    public BigDecimal getHeld() {
        return held;
    }

    public SupplierInvoiceDifferences setHeld(BigDecimal held) {
        this.held = held;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferences setHeld(double held) {
        return setHeld(BigDecimal.valueOf(held));
    }

    /**
     * Lo de las diferencias abiertas, con IVA.
     */
    public BigDecimal getOpen() {
        return open;
    }

    public SupplierInvoiceDifferences setOpen(BigDecimal open) {
        this.open = open;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferences setOpen(double open) {
        return setOpen(BigDecimal.valueOf(open));
    }

    /**
     * Lo que se paga.
     */
    public BigDecimal getPayable() {
        return payable;
    }

    public SupplierInvoiceDifferences setPayable(BigDecimal payable) {
        this.payable = payable;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferences setPayable(double payable) {
        return setPayable(BigDecimal.valueOf(payable));
    }

    /**
     * Cada línea contra su orden y lo recibido.
     */
    public List<SupplierInvoiceDifferencesLine> getLines() {
        return lines;
    }

    public SupplierInvoiceDifferences setLines(List<SupplierInvoiceDifferencesLine> lines) {
        this.lines = lines;
        return this;
    }
}
