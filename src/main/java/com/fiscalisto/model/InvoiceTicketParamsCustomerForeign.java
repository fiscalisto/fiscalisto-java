// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * InvoiceTicketParamsCustomerForeign: Con XEXX010101000: de dónde es y su tax ID.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceTicketParamsCustomerForeign {
    /**
     * País de residencia fiscal (c_Pais, ej. USA).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("country")
    private String country;

    /**
     * Su número de registro tributario allá.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * País de residencia fiscal (c_Pais, ej. USA).
     * <p>
     * Obligatorio.
     */
    public String getCountry() {
        return country;
    }

    public InvoiceTicketParamsCustomerForeign setCountry(String country) {
        this.country = country;
        return this;
    }

    /**
     * Su número de registro tributario allá.
     * <p>
     * Obligatorio.
     */
    public String getTaxId() {
        return taxId;
    }

    public InvoiceTicketParamsCustomerForeign setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }
}
