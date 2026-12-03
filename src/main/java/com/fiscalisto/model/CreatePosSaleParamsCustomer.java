// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CreatePosSaleParamsCustomer: El cliente, si se sabe (sus listas de precios aplican con su RFC).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosSaleParamsCustomer {
    /**
     * RFC del cliente.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * Nombre del cliente.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Correo del cliente.
     */
    @JsonProperty("email")
    private String email;

    /**
     * RFC del cliente.
     */
    public String getTaxId() {
        return taxId;
    }

    public CreatePosSaleParamsCustomer setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Nombre del cliente.
     */
    public String getName() {
        return name;
    }

    public CreatePosSaleParamsCustomer setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Correo del cliente.
     */
    public String getEmail() {
        return email;
    }

    public CreatePosSaleParamsCustomer setEmail(String email) {
        this.email = email;
        return this;
    }
}
