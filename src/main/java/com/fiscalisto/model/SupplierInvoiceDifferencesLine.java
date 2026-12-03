// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * SupplierInvoiceDifferencesLine: SupplierInvoiceDifferencesLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierInvoiceDifferencesLine {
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
     * Su NoIdentificacion.
     */
    @JsonProperty("code")
    private String code;

    /**
     * La cantidad facturada.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * El precio facturado.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * Lo pedido.
     */
    @JsonProperty("ordered_quantity")
    private BigDecimal orderedQuantity;

    /**
     * El precio de la orden.
     */
    @JsonProperty("ordered_price")
    private BigDecimal orderedPrice;

    /**
     * Lo recibido.
     */
    @JsonProperty("received_quantity")
    private BigDecimal receivedQuantity;

    /**
     * Lo que ya se había facturado de esa línea.
     */
    @JsonProperty("invoiced_before")
    private BigDecimal invoicedBefore;

    /**
     * Qué no coincide ([] si coincide).
     */
    @JsonProperty("kinds")
    private List<String> kinds;

    /**
     * En palabras.
     */
    @JsonProperty("text")
    private String text;

    /**
     * La diferencia, sin IVA.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * La diferencia con IVA.
     */
    @JsonProperty("amount_with_tax")
    private BigDecimal amountWithTax;

    /**
     * ok, open (se retiene), accepted (se paga como se facturó), credited (la cubre una nota de crédito) o replaced (otra factura la sustituye).
     * <p>
     * Valores: ok, open, accepted, credited, replaced.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Cuándo se aceptó.
     */
    @JsonProperty("accepted_at")
    private String acceptedAt;

    /**
     * La nota o factura que la cerró.
     */
    @JsonProperty("closed_by_uuid")
    private String closedByUuid;

    /**
     * Cuándo se le pidió que la corrija.
     */
    @JsonProperty("claimed_at")
    private String claimedAt;

    /**
     * La línea de la factura (-1: su total).
     */
    public Long getLine() {
        return line;
    }

    public SupplierInvoiceDifferencesLine setLine(Long line) {
        this.line = line;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setLine(long line) {
        return setLine(Long.valueOf(line));
    }

    /**
     * La descripción del concepto facturado.
     */
    public String getDescription() {
        return description;
    }

    public SupplierInvoiceDifferencesLine setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Su NoIdentificacion.
     */
    public String getCode() {
        return code;
    }

    public SupplierInvoiceDifferencesLine setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * La cantidad facturada.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public SupplierInvoiceDifferencesLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * El precio facturado.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public SupplierInvoiceDifferencesLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }

    /**
     * Lo pedido.
     */
    public BigDecimal getOrderedQuantity() {
        return orderedQuantity;
    }

    public SupplierInvoiceDifferencesLine setOrderedQuantity(BigDecimal orderedQuantity) {
        this.orderedQuantity = orderedQuantity;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setOrderedQuantity(double orderedQuantity) {
        return setOrderedQuantity(BigDecimal.valueOf(orderedQuantity));
    }

    /**
     * El precio de la orden.
     */
    public BigDecimal getOrderedPrice() {
        return orderedPrice;
    }

    public SupplierInvoiceDifferencesLine setOrderedPrice(BigDecimal orderedPrice) {
        this.orderedPrice = orderedPrice;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setOrderedPrice(double orderedPrice) {
        return setOrderedPrice(BigDecimal.valueOf(orderedPrice));
    }

    /**
     * Lo recibido.
     */
    public BigDecimal getReceivedQuantity() {
        return receivedQuantity;
    }

    public SupplierInvoiceDifferencesLine setReceivedQuantity(BigDecimal receivedQuantity) {
        this.receivedQuantity = receivedQuantity;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setReceivedQuantity(double receivedQuantity) {
        return setReceivedQuantity(BigDecimal.valueOf(receivedQuantity));
    }

    /**
     * Lo que ya se había facturado de esa línea.
     */
    public BigDecimal getInvoicedBefore() {
        return invoicedBefore;
    }

    public SupplierInvoiceDifferencesLine setInvoicedBefore(BigDecimal invoicedBefore) {
        this.invoicedBefore = invoicedBefore;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setInvoicedBefore(double invoicedBefore) {
        return setInvoicedBefore(BigDecimal.valueOf(invoicedBefore));
    }

    /**
     * Qué no coincide ([] si coincide).
     */
    public List<String> getKinds() {
        return kinds;
    }

    public SupplierInvoiceDifferencesLine setKinds(List<String> kinds) {
        this.kinds = kinds;
        return this;
    }

    /**
     * En palabras.
     */
    public String getText() {
        return text;
    }

    public SupplierInvoiceDifferencesLine setText(String text) {
        this.text = text;
        return this;
    }

    /**
     * La diferencia, sin IVA.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public SupplierInvoiceDifferencesLine setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * La diferencia con IVA.
     */
    public BigDecimal getAmountWithTax() {
        return amountWithTax;
    }

    public SupplierInvoiceDifferencesLine setAmountWithTax(BigDecimal amountWithTax) {
        this.amountWithTax = amountWithTax;
        return this;
    }

    @JsonIgnore
    public SupplierInvoiceDifferencesLine setAmountWithTax(double amountWithTax) {
        return setAmountWithTax(BigDecimal.valueOf(amountWithTax));
    }

    /**
     * ok, open (se retiene), accepted (se paga como se facturó), credited (la cubre una nota de crédito) o replaced (otra factura la sustituye).
     * <p>
     * Valores: ok, open, accepted, credited, replaced.
     */
    public String getStatus() {
        return status;
    }

    public SupplierInvoiceDifferencesLine setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Cuándo se aceptó.
     */
    public String getAcceptedAt() {
        return acceptedAt;
    }

    public SupplierInvoiceDifferencesLine setAcceptedAt(String acceptedAt) {
        this.acceptedAt = acceptedAt;
        return this;
    }

    /**
     * La nota o factura que la cerró.
     */
    public String getClosedByUuid() {
        return closedByUuid;
    }

    public SupplierInvoiceDifferencesLine setClosedByUuid(String closedByUuid) {
        this.closedByUuid = closedByUuid;
        return this;
    }

    /**
     * Cuándo se le pidió que la corrija.
     */
    public String getClaimedAt() {
        return claimedAt;
    }

    public SupplierInvoiceDifferencesLine setClaimedAt(String claimedAt) {
        this.claimedAt = claimedAt;
        return this;
    }
}
