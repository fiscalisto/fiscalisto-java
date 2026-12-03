// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RejectPurchaseOrderParams: los campos de «Rechazar una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectPurchaseOrderParams {
    /**
     * Un comentario para quien la hizo (obligatorio al rechazar).
     */
    @JsonProperty("note")
    private String note;

    /**
     * Un comentario para quien la hizo (obligatorio al rechazar).
     */
    public String getNote() {
        return note;
    }

    public RejectPurchaseOrderParams setNote(String note) {
        this.note = note;
        return this;
    }
}
