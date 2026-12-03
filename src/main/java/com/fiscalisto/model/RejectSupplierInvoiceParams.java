// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RejectSupplierInvoiceParams: los campos de «Rechazar una factura de proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectSupplierInvoiceParams {
    /**
     * Por qué la rechaza (hasta 1,000 caracteres): el proveedor lo ve en su portal.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Por qué la rechaza (hasta 1,000 caracteres): el proveedor lo ve en su portal.
     * <p>
     * Obligatorio.
     */
    public String getReason() {
        return reason;
    }

    public RejectSupplierInvoiceParams setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
