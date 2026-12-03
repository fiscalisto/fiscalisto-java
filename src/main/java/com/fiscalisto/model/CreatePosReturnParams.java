// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreatePosReturnParams: los campos de «Registrar una devolución».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosReturnParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * La venta (el id de su pos_sale).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("ticket_id")
    private String ticketId;

    /**
     * Los renglones que regresan.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("items")
    private List<CreatePosReturnParamsItem> items;

    /**
     * Cómo se reembolsa: 01, 03, 04 o 28 (nunca más de lo pagado de esa forma), `store_credit` (saldo a favor), `credit` (abono al fiado) o `exchange` (cambio).
     * <p>
     * Valores: 28, 01, 03, 04, store_credit, credit, exchange.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("refund_method")
    private String refundMethod;

    /**
     * El motivo.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Si la venta ya se facturó: timbrar la nota de crédito (por omisión, lo que diga la caja). Omitirla solo puede un supervisor.
     */
    @JsonProperty("credit_note")
    private Boolean creditNote;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePosReturnParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * La venta (el id de su pos_sale).
     * <p>
     * Obligatorio.
     */
    public String getTicketId() {
        return ticketId;
    }

    public CreatePosReturnParams setTicketId(String ticketId) {
        this.ticketId = ticketId;
        return this;
    }

    /**
     * Los renglones que regresan.
     * <p>
     * Obligatorio.
     */
    public List<CreatePosReturnParamsItem> getItems() {
        return items;
    }

    public CreatePosReturnParams setItems(List<CreatePosReturnParamsItem> items) {
        this.items = items;
        return this;
    }

    /**
     * Cómo se reembolsa: 01, 03, 04 o 28 (nunca más de lo pagado de esa forma), `store_credit` (saldo a favor), `credit` (abono al fiado) o `exchange` (cambio).
     * <p>
     * Valores: 28, 01, 03, 04, store_credit, credit, exchange.
     * <p>
     * Obligatorio.
     */
    public String getRefundMethod() {
        return refundMethod;
    }

    public CreatePosReturnParams setRefundMethod(String refundMethod) {
        this.refundMethod = refundMethod;
        return this;
    }

    /**
     * El motivo.
     * <p>
     * Obligatorio.
     */
    public String getReason() {
        return reason;
    }

    public CreatePosReturnParams setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Si la venta ya se facturó: timbrar la nota de crédito (por omisión, lo que diga la caja). Omitirla solo puede un supervisor.
     */
    public Boolean getCreditNote() {
        return creditNote;
    }

    public CreatePosReturnParams setCreditNote(Boolean creditNote) {
        this.creditNote = creditNote;
        return this;
    }
}
