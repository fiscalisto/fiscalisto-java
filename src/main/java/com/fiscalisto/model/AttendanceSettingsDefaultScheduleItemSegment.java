// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * AttendanceSettingsDefaultScheduleItemSegment: AttendanceSettingsDefaultScheduleItemSegment.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceSettingsDefaultScheduleItemSegment {
    /**
     * Entrada del tramo.
     */
    @JsonProperty("start")
    private String start;

    /**
     * Salida del tramo.
     */
    @JsonProperty("end")
    private String end;

    /**
     * Entrada del tramo.
     */
    public String getStart() {
        return start;
    }

    public AttendanceSettingsDefaultScheduleItemSegment setStart(String start) {
        this.start = start;
        return this;
    }

    /**
     * Salida del tramo.
     */
    public String getEnd() {
        return end;
    }

    public AttendanceSettingsDefaultScheduleItemSegment setEnd(String end) {
        this.end = end;
        return this;
    }
}
