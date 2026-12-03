// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RejectApprovalRequestParams: los campos de «Rechazar».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectApprovalRequestParams {
    /**
     * Por qué la rechaza (3 a 1,000 caracteres): le llega a quien la pidió. Una factura vuelve a borrador.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * Por qué la rechaza (3 a 1,000 caracteres): le llega a quien la pidió. Una factura vuelve a borrador.
     * <p>
     * Obligatorio.
     */
    public String getComment() {
        return comment;
    }

    public RejectApprovalRequestParams setComment(String comment) {
        this.comment = comment;
        return this;
    }
}
