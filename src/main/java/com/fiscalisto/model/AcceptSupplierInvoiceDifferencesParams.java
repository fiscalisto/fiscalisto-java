// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * AcceptSupplierInvoiceDifferencesParams: los campos de «Aceptar las diferencias con la orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AcceptSupplierInvoiceDifferencesParams {
    /**
     * Solo estas líneas de la factura (line de GET /v1/supplier_invoices/{id}/differences; -1 es la del total). Sin lines, todas.
     */
    @JsonProperty("lines")
    private List<Long> lines;

    /**
     * Solo estas líneas de la factura (line de GET /v1/supplier_invoices/{id}/differences; -1 es la del total). Sin lines, todas.
     */
    public List<Long> getLines() {
        return lines;
    }

    public AcceptSupplierInvoiceDifferencesParams setLines(List<Long> lines) {
        this.lines = lines;
        return this;
    }
}
