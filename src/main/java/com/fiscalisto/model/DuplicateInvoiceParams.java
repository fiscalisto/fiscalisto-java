// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DuplicateInvoiceParams: los campos de «Duplicar una factura en un borrador».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DuplicateInvoiceParams {
    /**
     * true: el borrador corrige y sustituye a esta factura (relación 04): al timbrarlo con POST /v1/invoices/{id}/stamp se cancela la original con motivo 01.
     */
    @JsonProperty("substitute")
    private Boolean substitute;

    /**
     * true: el borrador corrige y sustituye a esta factura (relación 04): al timbrarlo con POST /v1/invoices/{id}/stamp se cancela la original con motivo 01.
     */
    public Boolean getSubstitute() {
        return substitute;
    }

    public DuplicateInvoiceParams setSubstitute(Boolean substitute) {
        this.substitute = substitute;
        return this;
    }
}
