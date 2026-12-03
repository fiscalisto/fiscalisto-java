// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;

/**
 * PosReturn: Una devolución de Punto de venta, total o parcial.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosReturn {
    /**
     * Identificador de la devolución.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_return`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * El turno donde se registró.
     */
    @JsonProperty("session_id")
    private String sessionId;

    /**
     * La venta que se devolvió.
     */
    @JsonProperty("ticket_id")
    private String ticketId;

    /**
     * Lo que regresó.
     */
    @JsonProperty("items")
    private List<PosReturnItem> items;

    /**
     * Cómo se reembolsó.
     */
    @JsonProperty("refund_method")
    private String refundMethod;

    /**
     * Lo reembolsado.
     */
    @JsonProperty("refund_amount")
    private BigDecimal refundAmount;

    /**
     * El saldo a favor (SC-…) emitido, si se reembolsó así.
     */
    @JsonProperty("store_credit_code")
    private String storeCreditCode;

    /**
     * La nota de crédito timbrada, si la venta estaba facturada.
     */
    @JsonProperty("credit_note_uuid")
    private String creditNoteUuid;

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
     * Identificador de la devolución.
     */
    public String getId() {
        return id;
    }

    public PosReturn setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_return`).
     */
    public String getObject() {
        return object;
    }

    public PosReturn setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosReturn setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosReturn setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosReturn setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosReturn setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El turno donde se registró.
     */
    public String getSessionId() {
        return sessionId;
    }

    public PosReturn setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * La venta que se devolvió.
     */
    public String getTicketId() {
        return ticketId;
    }

    public PosReturn setTicketId(String ticketId) {
        this.ticketId = ticketId;
        return this;
    }

    /**
     * Lo que regresó.
     */
    public List<PosReturnItem> getItems() {
        return items;
    }

    public PosReturn setItems(List<PosReturnItem> items) {
        this.items = items;
        return this;
    }

    /**
     * Cómo se reembolsó.
     */
    public String getRefundMethod() {
        return refundMethod;
    }

    public PosReturn setRefundMethod(String refundMethod) {
        this.refundMethod = refundMethod;
        return this;
    }

    /**
     * Lo reembolsado.
     */
    public BigDecimal getRefundAmount() {
        return refundAmount;
    }

    public PosReturn setRefundAmount(BigDecimal refundAmount) {
        this.refundAmount = refundAmount;
        return this;
    }

    @JsonIgnore
    public PosReturn setRefundAmount(double refundAmount) {
        return setRefundAmount(BigDecimal.valueOf(refundAmount));
    }

    /**
     * El saldo a favor (SC-…) emitido, si se reembolsó así.
     */
    public String getStoreCreditCode() {
        return storeCreditCode;
    }

    public PosReturn setStoreCreditCode(String storeCreditCode) {
        this.storeCreditCode = storeCreditCode;
        return this;
    }

    /**
     * La nota de crédito timbrada, si la venta estaba facturada.
     */
    public String getCreditNoteUuid() {
        return creditNoteUuid;
    }

    public PosReturn setCreditNoteUuid(String creditNoteUuid) {
        this.creditNoteUuid = creditNoteUuid;
        return this;
    }

    /**
     * El motivo.
     */
    public String getReason() {
        return reason;
    }

    public PosReturn setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Cuándo se registró.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PosReturn setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
