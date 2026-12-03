// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePosReturnParamsItem: CreatePosReturnParamsItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosReturnParamsItem {
    /**
     * El renglón de la venta (line_index de su pos_sale).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("line_index")
    private Long lineIndex;

    /**
     * Cuánto regresa.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * `restock` regresa al inventario; `merma` se da de baja.
     * <p>
     * Valores: restock, merma.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("disposition")
    private String disposition;

    /**
     * El renglón de la venta (line_index de su pos_sale).
     * <p>
     * Obligatorio.
     */
    public Long getLineIndex() {
        return lineIndex;
    }

    public CreatePosReturnParamsItem setLineIndex(Long lineIndex) {
        this.lineIndex = lineIndex;
        return this;
    }

    @JsonIgnore
    public CreatePosReturnParamsItem setLineIndex(long lineIndex) {
        return setLineIndex(Long.valueOf(lineIndex));
    }

    /**
     * Cuánto regresa.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreatePosReturnParamsItem setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreatePosReturnParamsItem setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * `restock` regresa al inventario; `merma` se da de baja.
     * <p>
     * Valores: restock, merma.
     * <p>
     * Obligatorio.
     */
    public String getDisposition() {
        return disposition;
    }

    public CreatePosReturnParamsItem setDisposition(String disposition) {
        this.disposition = disposition;
        return this;
    }
}
