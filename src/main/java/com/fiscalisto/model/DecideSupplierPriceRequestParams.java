// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * DecideSupplierPriceRequestParams: los campos de «Decidir un cambio de precio».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DecideSupplierPriceRequestParams {
    /**
     * Los productos (prd_…) cuyo precio se aprueba; lo demás que espera en la propuesta se rechaza. [] la rechaza toda.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("approve")
    private List<String> approve;

    /**
     * Por qué (el proveedor lo ve), sobre todo al rechazar.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Los productos (prd_…) cuyo precio se aprueba; lo demás que espera en la propuesta se rechaza. [] la rechaza toda.
     * <p>
     * Obligatorio.
     */
    public List<String> getApprove() {
        return approve;
    }

    public DecideSupplierPriceRequestParams setApprove(List<String> approve) {
        this.approve = approve;
        return this;
    }

    /**
     * Por qué (el proveedor lo ve), sobre todo al rechazar.
     */
    public String getNote() {
        return note;
    }

    public DecideSupplierPriceRequestParams setNote(String note) {
        this.note = note;
        return this;
    }
}
