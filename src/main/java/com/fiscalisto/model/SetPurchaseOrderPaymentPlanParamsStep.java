// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * SetPurchaseOrderPaymentPlanParamsStep: SetPurchaseOrderPaymentPlanParamsStep.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseOrderPaymentPlanParamsStep {
    /**
     * Su nombre: «Anticipo», «Segundo pago», «Finiquito».
     * <p>
     * Obligatorio.
     */
    @JsonProperty("label")
    private String label;

    /**
     * percent: un % del total; amount: un monto fijo con IVA, en la moneda de la orden; rest: lo que falta (solo el último).
     * <p>
     * Valores: percent, amount, rest.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("share")
    private String share;

    /**
     * El % o el monto. No va con rest.
     */
    @JsonProperty("value")
    private BigDecimal value;

    /**
     * Desde cuándo cuenta: confirmation (el proveedor confirma la orden), delivery (entrega todo) o date (una fecha fija).
     * <p>
     * Valores: confirmation, delivery, date.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("from")
    private String from;

    /**
     * Cuántos días (o meses) después; negativo, antes de la entrega. Por omisión 0. No va con date.
     */
    @JsonProperty("offset")
    private Long offset;

    /**
     * days (por omisión) o months.
     * <p>
     * Valores: days, months.
     */
    @JsonProperty("unit")
    private String unit;

    /**
     * Con from date: el día (AAAA-MM-DD).
     */
    @JsonProperty("date")
    private String date;

    /**
     * Cómo lo factura el proveedor: advance, un CFDI de anticipo (clave 84111506, PUE), antes de la entrega; partial (por omisión), una factura por esa parte.
     * <p>
     * Valores: advance, partial.
     */
    @JsonProperty("invoice")
    private String invoice;

    /**
     * Su nombre: «Anticipo», «Segundo pago», «Finiquito».
     * <p>
     * Obligatorio.
     */
    public String getLabel() {
        return label;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * percent: un % del total; amount: un monto fijo con IVA, en la moneda de la orden; rest: lo que falta (solo el último).
     * <p>
     * Valores: percent, amount, rest.
     * <p>
     * Obligatorio.
     */
    public String getShare() {
        return share;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setShare(String share) {
        this.share = share;
        return this;
    }

    /**
     * El % o el monto. No va con rest.
     */
    public BigDecimal getValue() {
        return value;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setValue(BigDecimal value) {
        this.value = value;
        return this;
    }

    @JsonIgnore
    public SetPurchaseOrderPaymentPlanParamsStep setValue(double value) {
        return setValue(BigDecimal.valueOf(value));
    }

    /**
     * Desde cuándo cuenta: confirmation (el proveedor confirma la orden), delivery (entrega todo) o date (una fecha fija).
     * <p>
     * Valores: confirmation, delivery, date.
     * <p>
     * Obligatorio.
     */
    public String getFrom() {
        return from;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setFrom(String from) {
        this.from = from;
        return this;
    }

    /**
     * Cuántos días (o meses) después; negativo, antes de la entrega. Por omisión 0. No va con date.
     */
    public Long getOffset() {
        return offset;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setOffset(Long offset) {
        this.offset = offset;
        return this;
    }

    @JsonIgnore
    public SetPurchaseOrderPaymentPlanParamsStep setOffset(long offset) {
        return setOffset(Long.valueOf(offset));
    }

    /**
     * days (por omisión) o months.
     * <p>
     * Valores: days, months.
     */
    public String getUnit() {
        return unit;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    /**
     * Con from date: el día (AAAA-MM-DD).
     */
    public String getDate() {
        return date;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Cómo lo factura el proveedor: advance, un CFDI de anticipo (clave 84111506, PUE), antes de la entrega; partial (por omisión), una factura por esa parte.
     * <p>
     * Valores: advance, partial.
     */
    public String getInvoice() {
        return invoice;
    }

    public SetPurchaseOrderPaymentPlanParamsStep setInvoice(String invoice) {
        this.invoice = invoice;
        return this;
    }
}
