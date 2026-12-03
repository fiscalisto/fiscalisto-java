// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PosSalePayment: PosSalePayment.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosSalePayment {
    /**
     * Forma de pago de la caja.
     */
    @JsonProperty("method")
    private String method;

    /**
     * Lo que se aplicó a la venta.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Lo que entregó el cliente.
     */
    @JsonProperty("tendered")
    private BigDecimal tendered;

    /**
     * El cambio que se le dio.
     */
    @JsonProperty("change")
    private BigDecimal change;

    /**
     * Referencia del cobro.
     */
    @JsonProperty("reference")
    private String reference;

    /**
     * Forma de pago de la caja.
     */
    public String getMethod() {
        return method;
    }

    public PosSalePayment setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * Lo que se aplicó a la venta.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PosSalePayment setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PosSalePayment setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Lo que entregó el cliente.
     */
    public BigDecimal getTendered() {
        return tendered;
    }

    public PosSalePayment setTendered(BigDecimal tendered) {
        this.tendered = tendered;
        return this;
    }

    @JsonIgnore
    public PosSalePayment setTendered(double tendered) {
        return setTendered(BigDecimal.valueOf(tendered));
    }

    /**
     * El cambio que se le dio.
     */
    public BigDecimal getChange() {
        return change;
    }

    public PosSalePayment setChange(BigDecimal change) {
        this.change = change;
        return this;
    }

    @JsonIgnore
    public PosSalePayment setChange(double change) {
        return setChange(BigDecimal.valueOf(change));
    }

    /**
     * Referencia del cobro.
     */
    public String getReference() {
        return reference;
    }

    public PosSalePayment setReference(String reference) {
        this.reference = reference;
        return this;
    }
}
