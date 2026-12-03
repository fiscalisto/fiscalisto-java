// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PurchaseOrderHistoryEntry: Un paso del historial de una orden de compra, o un comentario.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderHistoryEntry {
    /**
     * La entrada (poe_…).
     */
    @JsonProperty("id")
    private String id;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * La orden (pur_…).
     */
    @JsonProperty("purchase_order")
    private String purchaseOrder;

    /**
     * Qué pasó: created, edited, approval_requested, approved, rejected, sent, viewed, supplier_confirmed, supplier_proposed_changes, invoice, received, registered, closed, canceled, reopened, payment, payment_voided, comment…
     */
    @JsonProperty("type")
    private String type;

    /**
     * Lo que se muestra: qué cambió, el comentario, la factura.
     */
    @JsonProperty("detail")
    private String detail;

    /**
     * El motivo de cambio, si se dio.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Quién: user (alguien en la app), api (una llave) o null (el proveedor o Fiscalisto).
     * <p>
     * Valores: user, api.
     */
    @JsonProperty("by")
    private String by;

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * La entrada (poe_…).
     */
    public String getId() {
        return id;
    }

    public PurchaseOrderHistoryEntry setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderHistoryEntry setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * La orden (pur_…).
     */
    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public PurchaseOrderHistoryEntry setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
        return this;
    }

    /**
     * Qué pasó: created, edited, approval_requested, approved, rejected, sent, viewed, supplier_confirmed, supplier_proposed_changes, invoice, received, registered, closed, canceled, reopened, payment, payment_voided, comment…
     */
    public String getType() {
        return type;
    }

    public PurchaseOrderHistoryEntry setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Lo que se muestra: qué cambió, el comentario, la factura.
     */
    public String getDetail() {
        return detail;
    }

    public PurchaseOrderHistoryEntry setDetail(String detail) {
        this.detail = detail;
        return this;
    }

    /**
     * El motivo de cambio, si se dio.
     */
    public String getReason() {
        return reason;
    }

    public PurchaseOrderHistoryEntry setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Quién: user (alguien en la app), api (una llave) o null (el proveedor o Fiscalisto).
     * <p>
     * Valores: user, api.
     */
    public String getBy() {
        return by;
    }

    public PurchaseOrderHistoryEntry setBy(String by) {
        this.by = by;
        return this;
    }

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PurchaseOrderHistoryEntry setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
