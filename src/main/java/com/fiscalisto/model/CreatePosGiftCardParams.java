// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePosGiftCardParams: los campos de «Emitir una tarjeta de regalo recargable».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosGiftCardParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Saldo inicial en pesos MXN.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Clave SAT de forma de pago del cobro (por omisión `01`).
     */
    @JsonProperty("method")
    private String method;

    /**
     * Nombre opcional del titular de la tarjeta.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * Correo opcional del titular.
     */
    @JsonProperty("customer_email")
    private String customerEmail;

    /**
     * Teléfono opcional del titular.
     */
    @JsonProperty("customer_phone")
    private String customerPhone;

    /**
     * Nota opcional de emisión.
     */
    @JsonProperty("note")
    private String note;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePosGiftCardParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Saldo inicial en pesos MXN.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public CreatePosGiftCardParams setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public CreatePosGiftCardParams setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Clave SAT de forma de pago del cobro (por omisión `01`).
     */
    public String getMethod() {
        return method;
    }

    public CreatePosGiftCardParams setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * Nombre opcional del titular de la tarjeta.
     */
    public String getCustomerName() {
        return customerName;
    }

    public CreatePosGiftCardParams setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }

    /**
     * Correo opcional del titular.
     */
    public String getCustomerEmail() {
        return customerEmail;
    }

    public CreatePosGiftCardParams setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
        return this;
    }

    /**
     * Teléfono opcional del titular.
     */
    public String getCustomerPhone() {
        return customerPhone;
    }

    public CreatePosGiftCardParams setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
        return this;
    }

    /**
     * Nota opcional de emisión.
     */
    public String getNote() {
        return note;
    }

    public CreatePosGiftCardParams setNote(String note) {
        this.note = note;
        return this;
    }
}
