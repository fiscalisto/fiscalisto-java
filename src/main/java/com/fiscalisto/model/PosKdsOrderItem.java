// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PosKdsOrderItem: PosKdsOrderItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosKdsOrderItem {
    /**
     * Nombre del platillo o bebida.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Cantidad solicitada.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Estación del artículo.
     * <p>
     * Valores: cocina, barra.
     */
    @JsonProperty("station")
    private String station;

    /**
     * Nota o modificador.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Si ya fue marcado como preparado.
     */
    @JsonProperty("done")
    private Boolean done;

    /**
     * Nombre del platillo o bebida.
     */
    public String getDescription() {
        return description;
    }

    public PosKdsOrderItem setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Cantidad solicitada.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public PosKdsOrderItem setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public PosKdsOrderItem setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Estación del artículo.
     * <p>
     * Valores: cocina, barra.
     */
    public String getStation() {
        return station;
    }

    public PosKdsOrderItem setStation(String station) {
        this.station = station;
        return this;
    }

    /**
     * Nota o modificador.
     */
    public String getNote() {
        return note;
    }

    public PosKdsOrderItem setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Si ya fue marcado como preparado.
     */
    public Boolean getDone() {
        return done;
    }

    public PosKdsOrderItem setDone(Boolean done) {
        this.done = done;
        return this;
    }
}
