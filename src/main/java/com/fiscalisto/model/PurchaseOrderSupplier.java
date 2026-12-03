// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PurchaseOrderSupplier: El proveedor.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderSupplier {
    /**
     * Su RFC (o la clave EXT-… de un proveedor extranjero).
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * A dónde se le mandan las órdenes.
     */
    @JsonProperty("email")
    private String email;

    /**
     * Su RFC (o la clave EXT-… de un proveedor extranjero).
     */
    public String getTaxId() {
        return taxId;
    }

    public PurchaseOrderSupplier setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public PurchaseOrderSupplier setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * A dónde se le mandan las órdenes.
     */
    public String getEmail() {
        return email;
    }

    public PurchaseOrderSupplier setEmail(String email) {
        this.email = email;
        return this;
    }
}
