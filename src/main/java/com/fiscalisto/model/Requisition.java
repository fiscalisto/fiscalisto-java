// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * Requisition: Una requisición: lo que un almacén le pide a Compras.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Requisition {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Su número: REQ-3.
     */
    @JsonProperty("number")
    private String number;

    /**
     * pending (espera a Compras), ordered (ya tiene orden), rejected o canceled.
     * <p>
     * Valores: pending, ordered, rejected, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El almacén que lo pide (whs_…).
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Para cuándo (AAAA-MM-DD).
     */
    @JsonProperty("needed_by")
    private String neededBy;

    /**
     * Su nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo que se pide.
     */
    @JsonProperty("lines")
    private List<RequisitionLine> lines;

    /**
     * Las órdenes de compra que salieron de ella.
     */
    @JsonProperty("purchase_orders")
    private List<String> purchaseOrders;

    /**
     * Por qué se rechazó.
     */
    @JsonProperty("rejection_reason")
    private String rejectionReason;

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo Compras la atendió o rechazó.
     */
    @JsonProperty("decided_at")
    private String decidedAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public Requisition setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public Requisition setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public Requisition setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public Requisition setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public Requisition setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public Requisition setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Su número: REQ-3.
     */
    public String getNumber() {
        return number;
    }

    public Requisition setNumber(String number) {
        this.number = number;
        return this;
    }

    /**
     * pending (espera a Compras), ordered (ya tiene orden), rejected o canceled.
     * <p>
     * Valores: pending, ordered, rejected, canceled.
     */
    public String getStatus() {
        return status;
    }

    public Requisition setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El almacén que lo pide (whs_…).
     */
    public String getWarehouse() {
        return warehouse;
    }

    public Requisition setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Para cuándo (AAAA-MM-DD).
     */
    public String getNeededBy() {
        return neededBy;
    }

    public Requisition setNeededBy(String neededBy) {
        this.neededBy = neededBy;
        return this;
    }

    /**
     * Su nota.
     */
    public String getNote() {
        return note;
    }

    public Requisition setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Lo que se pide.
     */
    public List<RequisitionLine> getLines() {
        return lines;
    }

    public Requisition setLines(List<RequisitionLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Las órdenes de compra que salieron de ella.
     */
    public List<String> getPurchaseOrders() {
        return purchaseOrders;
    }

    public Requisition setPurchaseOrders(List<String> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
        return this;
    }

    /**
     * Por qué se rechazó.
     */
    public String getRejectionReason() {
        return rejectionReason;
    }

    public Requisition setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
        return this;
    }

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public Requisition setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo Compras la atendió o rechazó.
     */
    public String getDecidedAt() {
        return decidedAt;
    }

    public Requisition setDecidedAt(String decidedAt) {
        this.decidedAt = decidedAt;
        return this;
    }
}
