// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ApproveStockAdjustmentParams: los campos de «Aprobar un ajuste».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApproveStockAdjustmentParams {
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

    public ApproveStockAdjustmentParams setNote(String note) {
        this.note = note;
        return this;
    }
}
