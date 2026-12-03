// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DecidePortalSupplierParams: los campos de «Aprobar, rechazar o suspender un proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DecidePortalSupplierParams {
    /**
     * approve: aprueba su alta (con todos sus documentos); reject: la rechaza; suspend: lo suspende (no puede mandar facturas); reactivate: lo vuelve a activar.
     * <p>
     * Valores: approve, reject, suspend, reactivate.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("decision")
    private String decision;

    /**
     * El motivo: obligatorio al rechazar o suspender (el proveedor lo ve).
     */
    @JsonProperty("note")
    private String note;

    /**
     * approve: aprueba su alta (con todos sus documentos); reject: la rechaza; suspend: lo suspende (no puede mandar facturas); reactivate: lo vuelve a activar.
     * <p>
     * Valores: approve, reject, suspend, reactivate.
     * <p>
     * Obligatorio.
     */
    public String getDecision() {
        return decision;
    }

    public DecidePortalSupplierParams setDecision(String decision) {
        this.decision = decision;
        return this;
    }

    /**
     * El motivo: obligatorio al rechazar o suspender (el proveedor lo ve).
     */
    public String getNote() {
        return note;
    }

    public DecidePortalSupplierParams setNote(String note) {
        this.note = note;
        return this;
    }
}
