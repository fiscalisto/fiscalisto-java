// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePosKdsOrderParamsItem: CreatePosKdsOrderParamsItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosKdsOrderParamsItem {
    /**
     * Descripción del platillo o bebida.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Cantidad solicitada.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Categoría opcional para rutear cocina/barra.
     */
    @JsonProperty("category")
    private String category;

    /**
     * Modificador o nota del platillo.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Descripción del platillo o bebida.
     * <p>
     * Obligatorio.
     */
    public String getDescription() {
        return description;
    }

    public CreatePosKdsOrderParamsItem setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Cantidad solicitada.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreatePosKdsOrderParamsItem setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreatePosKdsOrderParamsItem setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Categoría opcional para rutear cocina/barra.
     */
    public String getCategory() {
        return category;
    }

    public CreatePosKdsOrderParamsItem setCategory(String category) {
        this.category = category;
        return this;
    }

    /**
     * Modificador o nota del platillo.
     */
    public String getNote() {
        return note;
    }

    public CreatePosKdsOrderParamsItem setNote(String note) {
        this.note = note;
        return this;
    }
}
