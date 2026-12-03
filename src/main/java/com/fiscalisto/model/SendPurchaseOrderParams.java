// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SendPurchaseOrderParams: los campos de «Enviar una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SendPurchaseOrderParams {
    /**
     * Hasta 5 correos. Por omisión, el del proveedor en la orden y sus contactos que reciben órdenes.
     */
    @JsonProperty("to")
    private List<String> to;

    /**
     * Un mensaje en el correo.
     */
    @JsonProperty("message")
    private String message;

    /**
     * Hasta 5 correos. Por omisión, el del proveedor en la orden y sus contactos que reciben órdenes.
     */
    public List<String> getTo() {
        return to;
    }

    public SendPurchaseOrderParams setTo(List<String> to) {
        this.to = to;
        return this;
    }

    /**
     * Un mensaje en el correo.
     */
    public String getMessage() {
        return message;
    }

    public SendPurchaseOrderParams setMessage(String message) {
        this.message = message;
        return this;
    }
}
