// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * ReceivePurchaseOrderParams: los campos de «Recibir una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReceivePurchaseOrderParams {
    /**
     * Lo que llegó de cada línea.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("lines")
    private List<ReceivePurchaseOrderParamsLine> lines;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo que llegó de cada línea.
     * <p>
     * Obligatorio.
     */
    public List<ReceivePurchaseOrderParamsLine> getLines() {
        return lines;
    }

    public ReceivePurchaseOrderParams setLines(List<ReceivePurchaseOrderParamsLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public ReceivePurchaseOrderParams setNote(String note) {
        this.note = note;
        return this;
    }
}
