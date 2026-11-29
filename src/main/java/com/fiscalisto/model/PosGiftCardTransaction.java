// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PosGiftCardTransaction: PosGiftCardTransaction.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosGiftCardTransaction {
    /**
     * Identificador del movimiento.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de movimiento.
     * <p>
     * Valores: issue, reload, redeem, refund.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * Monto del movimiento en MXN.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Saldo restante tras el movimiento.
     */
    @JsonProperty("balance_after")
    private BigDecimal balanceAfter;

    /**
     * Clave SAT de forma de pago.
     */
    @JsonProperty("method")
    private String method;

    /**
     * Nota del movimiento.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Fecha y hora del movimiento.
     */
    @JsonProperty("at")
    private String at;

    /**
     * Identificador del movimiento.
     */
    public String getId() {
        return id;
    }

    public PosGiftCardTransaction setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de movimiento.
     * <p>
     * Valores: issue, reload, redeem, refund.
     */
    public String getKind() {
        return kind;
    }

    public PosGiftCardTransaction setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * Monto del movimiento en MXN.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PosGiftCardTransaction setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PosGiftCardTransaction setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Saldo restante tras el movimiento.
     */
    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public PosGiftCardTransaction setBalanceAfter(BigDecimal balanceAfter) {
        this.balanceAfter = balanceAfter;
        return this;
    }

    @JsonIgnore
    public PosGiftCardTransaction setBalanceAfter(double balanceAfter) {
        return setBalanceAfter(BigDecimal.valueOf(balanceAfter));
    }

    /**
     * Clave SAT de forma de pago.
     */
    public String getMethod() {
        return method;
    }

    public PosGiftCardTransaction setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * Nota del movimiento.
     */
    public String getNote() {
        return note;
    }

    public PosGiftCardTransaction setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Fecha y hora del movimiento.
     */
    public String getAt() {
        return at;
    }

    public PosGiftCardTransaction setAt(String at) {
        this.at = at;
        return this;
    }
}
