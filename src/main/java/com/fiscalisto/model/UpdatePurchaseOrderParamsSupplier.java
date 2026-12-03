// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdatePurchaseOrderParamsSupplier: El proveedor. Sin mandarlo, se queda el que tiene.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatePurchaseOrderParamsSupplier {
    /**
     * Su RFC (o, si está en el extranjero, la clave EXT-&lt;país&gt;-&lt;tax ID&gt; de su página de proveedor).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * Su nombre. Por omisión, el que ya tiene o el del SAT.
     */
    @JsonProperty("name")
    private String name;

    /**
     * A dónde se le mandan las órdenes. Por omisión, el que ya tiene.
     */
    @JsonProperty("email")
    private String email;

    /**
     * Su RFC (o, si está en el extranjero, la clave EXT-&lt;país&gt;-&lt;tax ID&gt; de su página de proveedor).
     * <p>
     * Obligatorio.
     */
    public String getTaxId() {
        return taxId;
    }

    public UpdatePurchaseOrderParamsSupplier setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Su nombre. Por omisión, el que ya tiene o el del SAT.
     */
    public String getName() {
        return name;
    }

    public UpdatePurchaseOrderParamsSupplier setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * A dónde se le mandan las órdenes. Por omisión, el que ya tiene.
     */
    public String getEmail() {
        return email;
    }

    public UpdatePurchaseOrderParamsSupplier setEmail(String email) {
        this.email = email;
        return this;
    }
}
