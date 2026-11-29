// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdatePosKdsOrderParams: los campos de «Actualizar estado o prioridad de una comanda KDS».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatePosKdsOrderParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Nuevo estado de la comanda en pantalla.
     * <p>
     * Valores: pending, preparing, ready, bumped, cancelled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Cambiar prioridad (`normal` o `rush`).
     * <p>
     * Valores: normal, rush.
     */
    @JsonProperty("priority")
    private String priority;

    /**
     * Índice del artículo (base 0) a marcar o desmarcar como listo.
     */
    @JsonProperty("toggle_item_index")
    private Long toggleItemIndex;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdatePosKdsOrderParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Nuevo estado de la comanda en pantalla.
     * <p>
     * Valores: pending, preparing, ready, bumped, cancelled.
     */
    public String getStatus() {
        return status;
    }

    public UpdatePosKdsOrderParams setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Cambiar prioridad (`normal` o `rush`).
     * <p>
     * Valores: normal, rush.
     */
    public String getPriority() {
        return priority;
    }

    public UpdatePosKdsOrderParams setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Índice del artículo (base 0) a marcar o desmarcar como listo.
     */
    public Long getToggleItemIndex() {
        return toggleItemIndex;
    }

    public UpdatePosKdsOrderParams setToggleItemIndex(Long toggleItemIndex) {
        this.toggleItemIndex = toggleItemIndex;
        return this;
    }

    @JsonIgnore
    public UpdatePosKdsOrderParams setToggleItemIndex(long toggleItemIndex) {
        return setToggleItemIndex(Long.valueOf(toggleItemIndex));
    }
}
