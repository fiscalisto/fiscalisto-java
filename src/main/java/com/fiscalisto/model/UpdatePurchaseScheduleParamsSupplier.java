// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdatePurchaseScheduleParamsSupplier: El proveedor.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatePurchaseScheduleParamsSupplier {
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

    public UpdatePurchaseScheduleParamsSupplier setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public UpdatePurchaseScheduleParamsSupplier setName(String name) {
        this.name = name;
        return this;
    }
}
