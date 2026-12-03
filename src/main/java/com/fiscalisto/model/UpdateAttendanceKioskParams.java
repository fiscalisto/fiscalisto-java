// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateAttendanceKioskParams: los campos de «Cambiar o dar de baja un checador».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateAttendanceKioskParams {
    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * true lo da de baja (o rechaza uno que espera): deja de funcionar al momento y hay que aprobarlo de nuevo.
     */
    @JsonProperty("revoked")
    private Boolean revoked;

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public UpdateAttendanceKioskParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * true lo da de baja (o rechaza uno que espera): deja de funcionar al momento y hay que aprobarlo de nuevo.
     */
    public Boolean getRevoked() {
        return revoked;
    }

    public UpdateAttendanceKioskParams setRevoked(Boolean revoked) {
        this.revoked = revoked;
        return this;
    }
}
