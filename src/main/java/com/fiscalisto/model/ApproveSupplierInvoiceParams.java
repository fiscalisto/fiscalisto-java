// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ApproveSupplierInvoiceParams: los campos de «Aprobar una factura de proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApproveSupplierInvoiceParams {
    /**
     * El día en que vence su pago, si no quiere el que calculan sus fechas de pago (AAAA-MM-DD).
     */
    @JsonProperty("due_on")
    private String dueOn;

    /**
     * El día en que vence su pago, si no quiere el que calculan sus fechas de pago (AAAA-MM-DD).
     */
    public String getDueOn() {
        return dueOn;
    }

    public ApproveSupplierInvoiceParams setDueOn(String dueOn) {
        this.dueOn = dueOn;
        return this;
    }
}
