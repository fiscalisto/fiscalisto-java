// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RejectPortalSupplierRequirementParams: los campos de «Rechazar lo que subió un proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectPortalSupplierRequirementParams {
    /**
     * El motivo: obligatorio al rechazar (el proveedor lo ve y le llega por correo).
     */
    @JsonProperty("note")
    private String note;

    /**
     * El motivo: obligatorio al rechazar (el proveedor lo ve y le llega por correo).
     */
    public String getNote() {
        return note;
    }

    public RejectPortalSupplierRequirementParams setNote(String note) {
        this.note = note;
        return this;
    }
}
