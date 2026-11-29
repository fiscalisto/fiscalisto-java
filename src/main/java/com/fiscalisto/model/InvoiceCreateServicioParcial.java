// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * InvoiceCreateServicioParcial: Complemento Servicios Parciales de Construcción 1.0 (inmuebles destinados a casa habitación).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceCreateServicioParcial {
    /**
     * Número de permiso, licencia o autorización de construcción (NumPerLicoAut).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("permit_number")
    private String permitNumber;

    /**
     * Domicilio del inmueble en construcción (Inmueble).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("property")
    private InvoiceCreateServicioParcialProperty property;

    /**
     * Número de permiso, licencia o autorización de construcción (NumPerLicoAut).
     * <p>
     * Obligatorio.
     */
    public String getPermitNumber() {
        return permitNumber;
    }

    public InvoiceCreateServicioParcial setPermitNumber(String permitNumber) {
        this.permitNumber = permitNumber;
        return this;
    }

    /**
     * Domicilio del inmueble en construcción (Inmueble).
     * <p>
     * Obligatorio.
     */
    public InvoiceCreateServicioParcialProperty getProperty() {
        return property;
    }

    public InvoiceCreateServicioParcial setProperty(InvoiceCreateServicioParcialProperty property) {
        this.property = property;
        return this;
    }
}
