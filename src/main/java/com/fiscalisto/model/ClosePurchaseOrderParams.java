// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ClosePurchaseOrderParams: los campos de «Cerrar una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClosePurchaseOrderParams {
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
     * Por qué: uno de los «Motivos de cambio» de Configurar compras.
     */
    public String getReason() {
        return reason;
    }

    public ClosePurchaseOrderParams setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public ClosePurchaseOrderParams setNote(String note) {
        this.note = note;
        return this;
    }
}
