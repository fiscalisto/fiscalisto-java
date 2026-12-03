// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * VoidPurchaseOrderPaymentParams: los campos de «Anular un pago de una orden».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoidPurchaseOrderPaymentParams {
    /**
     * Por qué se anula (queda en el historial).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Por qué se anula (queda en el historial).
     * <p>
     * Obligatorio.
     */
    public String getReason() {
        return reason;
    }

    public VoidPurchaseOrderPaymentParams setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
