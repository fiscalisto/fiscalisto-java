// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * PosKdsOrder: Una comanda activa o entregada en la pantalla de cocina y barra (KDS).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosKdsOrder {
    /**
     * Identificador de la comanda en pantalla.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_kds_order`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) dueño de la comanda.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Folio consecutivo diario de la comanda.
     */
    @JsonProperty("order_number")
    private Long orderNumber;

    /**
     * Nombre de la mesa, barra o pedido.
     */
    @JsonProperty("label")
    private String label;

    /**
     * Estación asignada.
     * <p>
     * Valores: all, cocina, barra.
     */
    @JsonProperty("station")
    private String station;

    /**
     * Estado actual en pantalla.
     * <p>
     * Valores: pending, preparing, ready, bumped, cancelled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Prioridad (`normal` o `rush`).
     * <p>
     * Valores: normal, rush.
     */
    @JsonProperty("priority")
    private String priority;

    /**
     * Caja que envió la comanda.
     */
    @JsonProperty("register_name")
    private String registerName;

    /**
     * Nota general de la comanda.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Artículos de la comanda.
     */
    @JsonProperty("items")
    private List<PosKdsOrderItem> items;

    /**
     * Hora en que pasó a preparación.
     */
    @JsonProperty("started_at")
    private String startedAt;

    /**
     * Hora en que quedó lista.
     */
    @JsonProperty("ready_at")
    private String readyAt;

    /**
     * Hora en que se entregó y retiró.
     */
    @JsonProperty("bumped_at")
    private String bumpedAt;

    /**
     * Hora de recepción en pantalla.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Identificador de la comanda en pantalla.
     */
    public String getId() {
        return id;
    }

    public PosKdsOrder setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_kds_order`).
     */
    public String getObject() {
        return object;
    }

    public PosKdsOrder setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosKdsOrder setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño de la comanda.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosKdsOrder setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosKdsOrder setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosKdsOrder setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Folio consecutivo diario de la comanda.
     */
    public Long getOrderNumber() {
        return orderNumber;
    }

    public PosKdsOrder setOrderNumber(Long orderNumber) {
        this.orderNumber = orderNumber;
        return this;
    }

    @JsonIgnore
    public PosKdsOrder setOrderNumber(long orderNumber) {
        return setOrderNumber(Long.valueOf(orderNumber));
    }

    /**
     * Nombre de la mesa, barra o pedido.
     */
    public String getLabel() {
        return label;
    }

    public PosKdsOrder setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Estación asignada.
     * <p>
     * Valores: all, cocina, barra.
     */
    public String getStation() {
        return station;
    }

    public PosKdsOrder setStation(String station) {
        this.station = station;
        return this;
    }

    /**
     * Estado actual en pantalla.
     * <p>
     * Valores: pending, preparing, ready, bumped, cancelled.
     */
    public String getStatus() {
        return status;
    }

    public PosKdsOrder setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Prioridad (`normal` o `rush`).
     * <p>
     * Valores: normal, rush.
     */
    public String getPriority() {
        return priority;
    }

    public PosKdsOrder setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Caja que envió la comanda.
     */
    public String getRegisterName() {
        return registerName;
    }

    public PosKdsOrder setRegisterName(String registerName) {
        this.registerName = registerName;
        return this;
    }

    /**
     * Nota general de la comanda.
     */
    public String getNote() {
        return note;
    }

    public PosKdsOrder setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Artículos de la comanda.
     */
    public List<PosKdsOrderItem> getItems() {
        return items;
    }

    public PosKdsOrder setItems(List<PosKdsOrderItem> items) {
        this.items = items;
        return this;
    }

    /**
     * Hora en que pasó a preparación.
     */
    public String getStartedAt() {
        return startedAt;
    }

    public PosKdsOrder setStartedAt(String startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    /**
     * Hora en que quedó lista.
     */
    public String getReadyAt() {
        return readyAt;
    }

    public PosKdsOrder setReadyAt(String readyAt) {
        this.readyAt = readyAt;
        return this;
    }

    /**
     * Hora en que se entregó y retiró.
     */
    public String getBumpedAt() {
        return bumpedAt;
    }

    public PosKdsOrder setBumpedAt(String bumpedAt) {
        this.bumpedAt = bumpedAt;
        return this;
    }

    /**
     * Hora de recepción en pantalla.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PosKdsOrder setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
