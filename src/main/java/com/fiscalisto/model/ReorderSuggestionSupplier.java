// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ReorderSuggestionSupplier: ReorderSuggestionSupplier.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReorderSuggestionSupplier {
    /**
     * Su RFC.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * Su nombre, o null.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su RFC.
     */
    public String getTaxId() {
        return taxId;
    }

    public ReorderSuggestionSupplier setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Su nombre, o null.
     */
    public String getName() {
        return name;
    }

    public ReorderSuggestionSupplier setName(String name) {
        this.name = name;
        return this;
    }
}
