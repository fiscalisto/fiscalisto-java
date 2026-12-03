// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CommentPurchaseOrderParams: los campos de «Comentar una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommentPurchaseOrderParams {
    /**
     * El comentario: queda en el historial, para su equipo (el proveedor no lo ve).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("text")
    private String text;

    /**
     * El comentario: queda en el historial, para su equipo (el proveedor no lo ve).
     * <p>
     * Obligatorio.
     */
    public String getText() {
        return text;
    }

    public CommentPurchaseOrderParams setText(String text) {
        this.text = text;
        return this;
    }
}
