// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RejectStockAdjustmentParams: los campos de «Rechazar un ajuste».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectStockAdjustmentParams {
    /**
     * Por qué, para el historial del ajuste.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Por qué, para el historial del ajuste.
     */
    public String getNote() {
        return note;
    }

    public RejectStockAdjustmentParams setNote(String note) {
        this.note = note;
        return this;
    }
}
