// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CancelPurchaseOrderParams: los campos de «Cancelar una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CancelPurchaseOrderParams {
    /**
     * Por qué: uno de los «Motivos de cambio» de Configurar compras.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Avisarle al proveedor por correo (una orden ya enviada), cuando Configurar compras dice «Preguntar cada vez».
     */
    @JsonProperty("notify_supplier")
    private Boolean notifySupplier;

    /**
     * Por qué: uno de los «Motivos de cambio» de Configurar compras.
     */
    public String getReason() {
        return reason;
    }

    public CancelPurchaseOrderParams setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public CancelPurchaseOrderParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Avisarle al proveedor por correo (una orden ya enviada), cuando Configurar compras dice «Preguntar cada vez».
     */
    public Boolean getNotifySupplier() {
        return notifySupplier;
    }

    public CancelPurchaseOrderParams setNotifySupplier(Boolean notifySupplier) {
        this.notifySupplier = notifySupplier;
        return this;
    }
}
