// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PurchaseOrderPayment: Un pago al proveedor registrado en una orden de compra.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderPayment {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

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
     * Cuánto, en la moneda de la orden.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Cuándo se pagó (AAAA-MM-DD).
     */
    @JsonProperty("paid_on")
    private String paidOn;

    /**
     * Cómo: forma de pago del SAT (03…) o una de la empresa (m_…).
     */
    @JsonProperty("method")
    private String method;

    /**
     * La referencia.
     */
    @JsonProperty("reference")
    private String reference;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * valid, o voided si se anuló.
     * <p>
     * Valores: valid, voided.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Por qué se anuló.
     */
    @JsonProperty("void_reason")
    private String voidReason;

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo se anuló.
     */
    @JsonProperty("voided_at")
    private String voidedAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public PurchaseOrderPayment setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PurchaseOrderPayment setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderPayment setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * La orden (pur_…).
     */
    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public PurchaseOrderPayment setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
        return this;
    }

    /**
     * Cuánto, en la moneda de la orden.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PurchaseOrderPayment setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPayment setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Cuándo se pagó (AAAA-MM-DD).
     */
    public String getPaidOn() {
        return paidOn;
    }

    public PurchaseOrderPayment setPaidOn(String paidOn) {
        this.paidOn = paidOn;
        return this;
    }

    /**
     * Cómo: forma de pago del SAT (03…) o una de la empresa (m_…).
     */
    public String getMethod() {
        return method;
    }

    public PurchaseOrderPayment setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * La referencia.
     */
    public String getReference() {
        return reference;
    }

    public PurchaseOrderPayment setReference(String reference) {
        this.reference = reference;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public PurchaseOrderPayment setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * valid, o voided si se anuló.
     * <p>
     * Valores: valid, voided.
     */
    public String getStatus() {
        return status;
    }

    public PurchaseOrderPayment setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Por qué se anuló.
     */
    public String getVoidReason() {
        return voidReason;
    }

    public PurchaseOrderPayment setVoidReason(String voidReason) {
        this.voidReason = voidReason;
        return this;
    }

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PurchaseOrderPayment setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo se anuló.
     */
    public String getVoidedAt() {
        return voidedAt;
    }

    public PurchaseOrderPayment setVoidedAt(String voidedAt) {
        this.voidedAt = voidedAt;
        return this;
    }
}
