// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * BulkPurchaseOrdersParams: los campos de «Enviar, cancelar o etiquetar varias».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BulkPurchaseOrdersParams {
    /**
     * Las órdenes (pur_…), de un mismo emisor.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("ids")
    private List<String> ids;

    /**
     * send: a cada proveedor la suya por correo, al que tiene en la orden. cancel: las que no han recibido nada. tag / untag: les pone o quita la etiqueta tag.
     * <p>
     * Valores: send, cancel, tag, untag.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("action")
    private String action;

    /**
     * La etiqueta (su nombre), para tag y untag.
     */
    @JsonProperty("tag")
    private String tag;

    /**
     * cancel: uno de los «Motivos de cambio» de Configurar compras.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * cancel: una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * cancel: a cada proveedor un solo correo con sus órdenes canceladas.
     */
    @JsonProperty("notify_supplier")
    private Boolean notifySupplier;

    /**
     * Las órdenes (pur_…), de un mismo emisor.
     * <p>
     * Obligatorio.
     */
    public List<String> getIds() {
        return ids;
    }

    public BulkPurchaseOrdersParams setIds(List<String> ids) {
        this.ids = ids;
        return this;
    }

    /**
     * send: a cada proveedor la suya por correo, al que tiene en la orden. cancel: las que no han recibido nada. tag / untag: les pone o quita la etiqueta tag.
     * <p>
     * Valores: send, cancel, tag, untag.
     * <p>
     * Obligatorio.
     */
    public String getAction() {
        return action;
    }

    public BulkPurchaseOrdersParams setAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * La etiqueta (su nombre), para tag y untag.
     */
    public String getTag() {
        return tag;
    }

    public BulkPurchaseOrdersParams setTag(String tag) {
        this.tag = tag;
        return this;
    }

    /**
     * cancel: uno de los «Motivos de cambio» de Configurar compras.
     */
    public String getReason() {
        return reason;
    }

    public BulkPurchaseOrdersParams setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * cancel: una nota.
     */
    public String getNote() {
        return note;
    }

    public BulkPurchaseOrdersParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * cancel: a cada proveedor un solo correo con sus órdenes canceladas.
     */
    public Boolean getNotifySupplier() {
        return notifySupplier;
    }

    public BulkPurchaseOrdersParams setNotifySupplier(Boolean notifySupplier) {
        this.notifySupplier = notifySupplier;
        return this;
    }
}
