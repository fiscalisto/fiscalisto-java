// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateAttendancePersonParamsRotation: UpdateAttendancePersonParamsRotation.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateAttendancePersonParamsRotation {
    /**
     * El rol de turnos (atr_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("id")
    private String id;

    /**
     * El día (AAAA-MM-DD) en que cae el primer día del rol.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("start")
    private String start;

    /**
     * El rol de turnos (atr_…).
     * <p>
     * Obligatorio.
     */
    public String getId() {
        return id;
    }

    public UpdateAttendancePersonParamsRotation setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * El día (AAAA-MM-DD) en que cae el primer día del rol.
     * <p>
     * Obligatorio.
     */
    public String getStart() {
        return start;
    }

    public UpdateAttendancePersonParamsRotation setStart(String start) {
        this.start = start;
        return this;
    }
}
