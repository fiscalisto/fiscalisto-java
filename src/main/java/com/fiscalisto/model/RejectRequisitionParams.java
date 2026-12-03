// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RejectRequisitionParams: los campos de «Rechazar una requisición».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectRequisitionParams {
    /**
     * Por qué se rechaza: le llega a quien la pidió.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Por qué se rechaza: le llega a quien la pidió.
     * <p>
     * Obligatorio.
     */
    public String getReason() {
        return reason;
    }

    public RejectRequisitionParams setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
