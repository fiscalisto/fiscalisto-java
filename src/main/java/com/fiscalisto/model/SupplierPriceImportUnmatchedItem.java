// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * SupplierPriceImportUnmatchedItem: SupplierPriceImportUnmatchedItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierPriceImportUnmatchedItem {
    /**
     * El renglón (desde 0) de rows.
     */
    @JsonProperty("row")
    private Long row;

    /**
     * Por qué no se encontró su producto.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * El renglón (desde 0) de rows.
     */
    public Long getRow() {
        return row;
    }

    public SupplierPriceImportUnmatchedItem setRow(Long row) {
        this.row = row;
        return this;
    }

    @JsonIgnore
    public SupplierPriceImportUnmatchedItem setRow(long row) {
        return setRow(Long.valueOf(row));
    }

    /**
     * Por qué no se encontró su producto.
     */
    public String getReason() {
        return reason;
    }

    public SupplierPriceImportUnmatchedItem setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
