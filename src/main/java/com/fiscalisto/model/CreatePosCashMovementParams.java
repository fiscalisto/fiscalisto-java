// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePosCashMovementParams: los campos de «Registrar un ingreso o retiro de efectivo».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosCashMovementParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * `in`: ingreso o fondo al cajón; `out`: retiro o sangría.
     * <p>
     * Valores: in, out.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * El monto, en pesos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * El motivo.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePosCashMovementParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * `in`: ingreso o fondo al cajón; `out`: retiro o sangría.
     * <p>
     * Valores: in, out.
     * <p>
     * Obligatorio.
     */
    public String getKind() {
        return kind;
    }

    public CreatePosCashMovementParams setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * El monto, en pesos.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public CreatePosCashMovementParams setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public CreatePosCashMovementParams setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * El motivo.
     * <p>
     * Obligatorio.
     */
    public String getReason() {
        return reason;
    }

    public CreatePosCashMovementParams setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
