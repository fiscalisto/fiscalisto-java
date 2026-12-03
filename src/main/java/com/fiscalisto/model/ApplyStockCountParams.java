// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ApplyStockCountParams: los campos de «Aplicar un conteo».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApplyStockCountParams {
    /**
     * true: lo que no se contó quedó en cero (sale del inventario). Por omisión, lo no contado no cambia.
     */
    @JsonProperty("uncounted_as_zero")
    private Boolean uncountedAsZero;

    /**
     * true: lo que no se contó quedó en cero (sale del inventario). Por omisión, lo no contado no cambia.
     */
    public Boolean getUncountedAsZero() {
        return uncountedAsZero;
    }

    public ApplyStockCountParams setUncountedAsZero(Boolean uncountedAsZero) {
        this.uncountedAsZero = uncountedAsZero;
        return this;
    }
}
