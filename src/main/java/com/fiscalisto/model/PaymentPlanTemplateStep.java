// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PaymentPlanTemplateStep: PaymentPlanTemplateStep.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentPlanTemplateStep {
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
     * Su nombre: «Anticipo», «Finiquito».
     */
    public String getLabel() {
        return label;
    }

    public PaymentPlanTemplateStep setLabel(String label) {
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

    public PaymentPlanTemplateStep setShare(String share) {
        this.share = share;
        return this;
    }

    /**
     * El % o el monto; null con rest.
     */
    public BigDecimal getValue() {
        return value;
    }

    public PaymentPlanTemplateStep setValue(BigDecimal value) {
        this.value = value;
        return this;
    }

    @JsonIgnore
    public PaymentPlanTemplateStep setValue(double value) {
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

    public PaymentPlanTemplateStep setFrom(String from) {
        this.from = from;
        return this;
    }

    /**
     * Días o meses después (negativo: antes de la entrega).
     */
    public Long getOffset() {
        return offset;
    }

    public PaymentPlanTemplateStep setOffset(Long offset) {
        this.offset = offset;
        return this;
    }

    @JsonIgnore
    public PaymentPlanTemplateStep setOffset(long offset) {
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

    public PaymentPlanTemplateStep setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    /**
     * Con from date, el día (AAAA-MM-DD).
     */
    public String getDate() {
        return date;
    }

    public PaymentPlanTemplateStep setDate(String date) {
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

    public PaymentPlanTemplateStep setInvoice(String invoice) {
        this.invoice = invoice;
        return this;
    }
}
