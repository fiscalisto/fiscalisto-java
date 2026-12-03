// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * PosCashMovement: Un ingreso o retiro de efectivo del cajón durante un turno.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosCashMovement {
    /**
     * Identificador del movimiento.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_cash_movement`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) dueño del turno.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * El turno donde se registró.
     */
    @JsonProperty("session_id")
    private String sessionId;

    /**
     * `in`: ingreso o fondo al cajón; `out`: retiro o sangría.
     * <p>
     * Valores: in, out.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * El monto, en pesos.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * El motivo.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Cuándo se registró.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Identificador del movimiento.
     */
    public String getId() {
        return id;
    }

    public PosCashMovement setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_cash_movement`).
     */
    public String getObject() {
        return object;
    }

    public PosCashMovement setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosCashMovement setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño del turno.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosCashMovement setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosCashMovement setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosCashMovement setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El turno donde se registró.
     */
    public String getSessionId() {
        return sessionId;
    }

    public PosCashMovement setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * `in`: ingreso o fondo al cajón; `out`: retiro o sangría.
     * <p>
     * Valores: in, out.
     */
    public String getKind() {
        return kind;
    }

    public PosCashMovement setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * El monto, en pesos.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PosCashMovement setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PosCashMovement setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * El motivo.
     */
    public String getReason() {
        return reason;
    }

    public PosCashMovement setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Cuándo se registró.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PosCashMovement setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
