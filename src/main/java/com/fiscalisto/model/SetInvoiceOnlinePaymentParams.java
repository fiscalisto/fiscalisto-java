// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * SetInvoiceOnlinePaymentParams: los campos de «Cambiar el cobro en línea de una factura».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetInvoiceOnlinePaymentParams {
    /**
     * auto: según las reglas del emisor y del cliente; allow: permitirlo en esta factura; stripe o mercadopago: solo ese; off: solo transferencia (SPEI). Todo menos off pide empresa:cuentas.
     * <p>
     * Valores: auto, allow, off, stripe, mercadopago.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("mode")
    private String mode;

    /**
     * auto: según las reglas del emisor y del cliente; allow: permitirlo en esta factura; stripe o mercadopago: solo ese; off: solo transferencia (SPEI). Todo menos off pide empresa:cuentas.
     * <p>
     * Valores: auto, allow, off, stripe, mercadopago.
     * <p>
     * Obligatorio.
     */
    public String getMode() {
        return mode;
    }

    public SetInvoiceOnlinePaymentParams setMode(String mode) {
        this.mode = mode;
        return this;
    }
}
