// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePurchaseOrderPaymentParams: los campos de «Registrar un pago de una orden».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePurchaseOrderPaymentParams {
    /**
     * Cuánto se pagó, en la moneda de la orden.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Cuándo (AAAA-MM-DD), hoy o antes.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("paid_on")
    private String paidOn;

    /**
     * Cómo: una forma de pago del SAT (03 transferencia, 01 efectivo…) o una de las de su empresa (m_…, Configurar compras › Pagos).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("method")
    private String method;

    /**
     * La referencia de la transferencia, el número de cheque…
     */
    @JsonProperty("reference")
    private String reference;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Cuánto se pagó, en la moneda de la orden.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public CreatePurchaseOrderPaymentParams setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderPaymentParams setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Cuándo (AAAA-MM-DD), hoy o antes.
     * <p>
     * Obligatorio.
     */
    public String getPaidOn() {
        return paidOn;
    }

    public CreatePurchaseOrderPaymentParams setPaidOn(String paidOn) {
        this.paidOn = paidOn;
        return this;
    }

    /**
     * Cómo: una forma de pago del SAT (03 transferencia, 01 efectivo…) o una de las de su empresa (m_…, Configurar compras › Pagos).
     * <p>
     * Obligatorio.
     */
    public String getMethod() {
        return method;
    }

    public CreatePurchaseOrderPaymentParams setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * La referencia de la transferencia, el número de cheque…
     */
    public String getReference() {
        return reference;
    }

    public CreatePurchaseOrderPaymentParams setReference(String reference) {
        this.reference = reference;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public CreatePurchaseOrderPaymentParams setNote(String note) {
        this.note = note;
        return this;
    }
}
