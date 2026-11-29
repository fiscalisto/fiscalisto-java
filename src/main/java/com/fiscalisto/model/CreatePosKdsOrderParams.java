// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreatePosKdsOrderParams: los campos de «Enviar comanda a la pantalla de cocina o barra (KDS)».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosKdsOrderParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Nombre de la mesa, barra o pedido (ej. «Mesa 4»).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("label")
    private String label;

    /**
     * Estación destino: `all` (clasifica cada platillo), `cocina` o `barra`.
     * <p>
     * Valores: all, cocina, barra.
     */
    @JsonProperty("station")
    private String station;

    /**
     * Prioridad en pantalla: `normal` o `rush` (urgente).
     * <p>
     * Valores: normal, rush.
     */
    @JsonProperty("priority")
    private String priority;

    /**
     * Nombre opcional de la caja que envía la comanda.
     */
    @JsonProperty("register_name")
    private String registerName;

    /**
     * Nota general para cocina o barra.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Artículos incluidos en la comanda.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("items")
    private List<CreatePosKdsOrderParamsItem> items;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePosKdsOrderParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Nombre de la mesa, barra o pedido (ej. «Mesa 4»).
     * <p>
     * Obligatorio.
     */
    public String getLabel() {
        return label;
    }

    public CreatePosKdsOrderParams setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Estación destino: `all` (clasifica cada platillo), `cocina` o `barra`.
     * <p>
     * Valores: all, cocina, barra.
     */
    public String getStation() {
        return station;
    }

    public CreatePosKdsOrderParams setStation(String station) {
        this.station = station;
        return this;
    }

    /**
     * Prioridad en pantalla: `normal` o `rush` (urgente).
     * <p>
     * Valores: normal, rush.
     */
    public String getPriority() {
        return priority;
    }

    public CreatePosKdsOrderParams setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Nombre opcional de la caja que envía la comanda.
     */
    public String getRegisterName() {
        return registerName;
    }

    public CreatePosKdsOrderParams setRegisterName(String registerName) {
        this.registerName = registerName;
        return this;
    }

    /**
     * Nota general para cocina o barra.
     */
    public String getNote() {
        return note;
    }

    public CreatePosKdsOrderParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Artículos incluidos en la comanda.
     * <p>
     * Obligatorio.
     */
    public List<CreatePosKdsOrderParamsItem> getItems() {
        return items;
    }

    public CreatePosKdsOrderParams setItems(List<CreatePosKdsOrderParamsItem> items) {
        this.items = items;
        return this;
    }
}
