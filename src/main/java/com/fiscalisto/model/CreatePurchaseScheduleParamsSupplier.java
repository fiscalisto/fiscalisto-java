// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CreatePurchaseScheduleParamsSupplier: El proveedor.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePurchaseScheduleParamsSupplier {
    /**
     * Su RFC.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su RFC.
     * <p>
     * Obligatorio.
     */
    public String getTaxId() {
        return taxId;
    }

    public CreatePurchaseScheduleParamsSupplier setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public CreatePurchaseScheduleParamsSupplier setName(String name) {
        this.name = name;
        return this;
    }
}
