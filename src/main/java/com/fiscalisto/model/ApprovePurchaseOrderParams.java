// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ApprovePurchaseOrderParams: los campos de «Aprobar una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovePurchaseOrderParams {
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

    public ApprovePurchaseOrderParams setNote(String note) {
        this.note = note;
        return this;
    }
}
