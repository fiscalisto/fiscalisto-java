// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CreateDirectPurchaseParamsSeller: Datos del enajenante o copropietarios enajenantes (DatosEnajenante).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateDirectPurchaseParamsSeller {
    /**
     * A quién se le compró: «Mercado de Jamaica, puesto 14».
     * <p>
     * Obligatorio.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su RFC, si tiene. Sin él, XAXX010101000.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * A quién se le compró: «Mercado de Jamaica, puesto 14».
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public CreateDirectPurchaseParamsSeller setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Su RFC, si tiene. Sin él, XAXX010101000.
     */
    public String getTaxId() {
        return taxId;
    }

    public CreateDirectPurchaseParamsSeller setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }
}
