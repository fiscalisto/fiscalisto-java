// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CreateInvoiceShareLinkParams: los campos de «Crear un enlace para descargar una factura».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateInvoiceShareLinkParams {
    /**
     * Cuántos días dura el enlace, de 1 a 30. Por omisión, 1.
     */
    @JsonProperty("days")
    private Long days;

    /**
     * Cuántos días dura el enlace, de 1 a 30. Por omisión, 1.
     */
    public Long getDays() {
        return days;
    }

    public CreateInvoiceShareLinkParams setDays(Long days) {
        this.days = days;
        return this;
    }

    @JsonIgnore
    public CreateInvoiceShareLinkParams setDays(long days) {
        return setDays(Long.valueOf(days));
    }
}
