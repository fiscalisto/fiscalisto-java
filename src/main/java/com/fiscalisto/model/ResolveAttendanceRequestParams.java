// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ResolveAttendanceRequestParams: los campos de «Aprobar o rechazar una corrección».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResolveAttendanceRequestParams {
    /**
     * approved: se hace la marca pedida (o se cambia la que estaba mal), con el motivo del empleado; rejected: no se hace, y el empleado ve comment en su enlace.
     * <p>
     * Valores: approved, rejected.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Por qué (obligatorio al rechazar; el empleado lo ve).
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * approved: se hace la marca pedida (o se cambia la que estaba mal), con el motivo del empleado; rejected: no se hace, y el empleado ve comment en su enlace.
     * <p>
     * Valores: approved, rejected.
     * <p>
     * Obligatorio.
     */
    public String getStatus() {
        return status;
    }

    public ResolveAttendanceRequestParams setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Por qué (obligatorio al rechazar; el empleado lo ve).
     */
    public String getComment() {
        return comment;
    }

    public ResolveAttendanceRequestParams setComment(String comment) {
        this.comment = comment;
        return this;
    }
}
