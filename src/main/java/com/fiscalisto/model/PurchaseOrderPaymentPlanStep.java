// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseOrderPaymentPlanStep: PurchaseOrderPaymentPlanStep.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderPaymentPlanStep {
    /**
     * Su nombre: «Anticipo», «Finiquito».
     */
    @JsonProperty("label")
    private String label;

    /**
     * percent: un % del total; amount: un monto fijo con IVA; rest: lo que falta.
     * <p>
     * Valores: percent, amount, rest.
     */
    @JsonProperty("share")
    private String share;

    /**
     * El % o el monto; null con rest.
     */
    @JsonProperty("value")
    private BigDecimal value;

    /**
     * Desde cuándo cuenta: confirmation (el proveedor confirma), delivery (entrega todo) o date.
     * <p>
     * Valores: confirmation, delivery, date.
     */
    @JsonProperty("from")
    private String from;

    /**
     * Días o meses después (negativo: antes de la entrega).
     */
    @JsonProperty("offset")
    private Long offset;

    /**
     * days o months.
     * <p>
     * Valores: days, months.
     */
    @JsonProperty("unit")
    private String unit;

    /**
     * Con from date, el día (AAAA-MM-DD).
     */
    @JsonProperty("date")
    private String date;

    /**
     * advance: un CFDI de anticipo (clave 84111506), antes de la entrega; partial: una factura por esa parte.
     * <p>
     * Valores: advance, partial.
     */
    @JsonProperty("invoice")
    private String invoice;

    /**
     * Cuánto es esa parte.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Lo que ya facturó el proveedor de esa parte.
     */
    @JsonProperty("invoiced")
    private BigDecimal invoiced;

    /**
     * Cuánto se facturó.
     * <p>
     * Valores: pending, partial, invoiced.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Cuándo se paga (AAAA-MM-DD).
     */
    @JsonProperty("due_on")
    private String dueOn;

    /**
     * true si la fecha aún es un estimado (no ha confirmado o entregado).
     */
    @JsonProperty("due_estimated")
    private Boolean dueEstimated;

    /**
     * Se paga antes de que llegue la mercancía: el Portal de proveedores no la retiene por «no recibido».
     */
    @JsonProperty("before_delivery")
    private Boolean beforeDelivery;

    /**
     * Los folios fiscales que la cubren.
     */
    @JsonProperty("invoices")
    private List<String> invoices;

    /**
     * Su nombre: «Anticipo», «Finiquito».
     */
    public String getLabel() {
        return label;
    }

    public PurchaseOrderPaymentPlanStep setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * percent: un % del total; amount: un monto fijo con IVA; rest: lo que falta.
     * <p>
     * Valores: percent, amount, rest.
     */
    public String getShare() {
        return share;
    }

    public PurchaseOrderPaymentPlanStep setShare(String share) {
        this.share = share;
        return this;
    }

    /**
     * El % o el monto; null con rest.
     */
    public BigDecimal getValue() {
        return value;
    }

    public PurchaseOrderPaymentPlanStep setValue(BigDecimal value) {
        this.value = value;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlanStep setValue(double value) {
        return setValue(BigDecimal.valueOf(value));
    }

    /**
     * Desde cuándo cuenta: confirmation (el proveedor confirma), delivery (entrega todo) o date.
     * <p>
     * Valores: confirmation, delivery, date.
     */
    public String getFrom() {
        return from;
    }

    public PurchaseOrderPaymentPlanStep setFrom(String from) {
        this.from = from;
        return this;
    }

    /**
     * Días o meses después (negativo: antes de la entrega).
     */
    public Long getOffset() {
        return offset;
    }

    public PurchaseOrderPaymentPlanStep setOffset(Long offset) {
        this.offset = offset;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlanStep setOffset(long offset) {
        return setOffset(Long.valueOf(offset));
    }

    /**
     * days o months.
     * <p>
     * Valores: days, months.
     */
    public String getUnit() {
        return unit;
    }

    public PurchaseOrderPaymentPlanStep setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    /**
     * Con from date, el día (AAAA-MM-DD).
     */
    public String getDate() {
        return date;
    }

    public PurchaseOrderPaymentPlanStep setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * advance: un CFDI de anticipo (clave 84111506), antes de la entrega; partial: una factura por esa parte.
     * <p>
     * Valores: advance, partial.
     */
    public String getInvoice() {
        return invoice;
    }

    public PurchaseOrderPaymentPlanStep setInvoice(String invoice) {
        this.invoice = invoice;
        return this;
    }

    /**
     * Cuánto es esa parte.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PurchaseOrderPaymentPlanStep setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlanStep setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Lo que ya facturó el proveedor de esa parte.
     */
    public BigDecimal getInvoiced() {
        return invoiced;
    }

    public PurchaseOrderPaymentPlanStep setInvoiced(BigDecimal invoiced) {
        this.invoiced = invoiced;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlanStep setInvoiced(double invoiced) {
        return setInvoiced(BigDecimal.valueOf(invoiced));
    }

    /**
     * Cuánto se facturó.
     * <p>
     * Valores: pending, partial, invoiced.
     */
    public String getStatus() {
        return status;
    }

    public PurchaseOrderPaymentPlanStep setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Cuándo se paga (AAAA-MM-DD).
     */
    public String getDueOn() {
        return dueOn;
    }

    public PurchaseOrderPaymentPlanStep setDueOn(String dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    /**
     * true si la fecha aún es un estimado (no ha confirmado o entregado).
     */
    public Boolean getDueEstimated() {
        return dueEstimated;
    }

    public PurchaseOrderPaymentPlanStep setDueEstimated(Boolean dueEstimated) {
        this.dueEstimated = dueEstimated;
        return this;
    }

    /**
     * Se paga antes de que llegue la mercancía: el Portal de proveedores no la retiene por «no recibido».
     */
    public Boolean getBeforeDelivery() {
        return beforeDelivery;
    }

    public PurchaseOrderPaymentPlanStep setBeforeDelivery(Boolean beforeDelivery) {
        this.beforeDelivery = beforeDelivery;
        return this;
    }

    /**
     * Los folios fiscales que la cubren.
     */
    public List<String> getInvoices() {
        return invoices;
    }

    public PurchaseOrderPaymentPlanStep setInvoices(List<String> invoices) {
        this.invoices = invoices;
        return this;
    }
}
