// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * MessageSupplierInvoiceParams: los campos de «Escribirle al proveedor sobre una factura».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MessageSupplierInvoiceParams {
    /**
     * El mensaje (hasta 1,000 caracteres): le llega al proveedor por correo y queda en el historial de la factura.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("text")
    private String text;

    /**
     * El mensaje (hasta 1,000 caracteres): le llega al proveedor por correo y queda en el historial de la factura.
     * <p>
     * Obligatorio.
     */
    public String getText() {
        return text;
    }

    public MessageSupplierInvoiceParams setText(String text) {
        this.text = text;
        return this;
    }
}
