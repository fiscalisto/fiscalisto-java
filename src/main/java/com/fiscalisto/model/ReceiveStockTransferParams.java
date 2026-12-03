// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * ReceiveStockTransferParams: los campos de «Recibir un traspaso».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReceiveStockTransferParams {
    /**
     * Lo que de verdad llegó de alguna línea; las que no mande llegan completas.
     */
    @JsonProperty("lines")
    private List<ReceiveStockTransferParamsLine> lines;

    /**
     * Lo que de verdad llegó de alguna línea; las que no mande llegan completas.
     */
    public List<ReceiveStockTransferParamsLine> getLines() {
        return lines;
    }

    public ReceiveStockTransferParams setLines(List<ReceiveStockTransferParamsLine> lines) {
        this.lines = lines;
        return this;
    }
}
