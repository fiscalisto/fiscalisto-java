// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * ReloadPosGiftCardParams: los campos de «Recargar saldo a una tarjeta de regalo».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReloadPosGiftCardParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Monto a recargar en pesos MXN.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Clave SAT de forma de pago de la recarga.
     */
    @JsonProperty("method")
    private String method;

    /**
     * Nota opcional de la recarga.
     */
    @JsonProperty("note")
    private String note;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public ReloadPosGiftCardParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Monto a recargar en pesos MXN.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public ReloadPosGiftCardParams setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public ReloadPosGiftCardParams setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Clave SAT de forma de pago de la recarga.
     */
    public String getMethod() {
        return method;
    }

    public ReloadPosGiftCardParams setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * Nota opcional de la recarga.
     */
    public String getNote() {
        return note;
    }

    public ReloadPosGiftCardParams setNote(String note) {
        this.note = note;
        return this;
    }
}
