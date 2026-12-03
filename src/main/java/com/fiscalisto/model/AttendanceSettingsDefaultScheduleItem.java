// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * AttendanceSettingsDefaultScheduleItem: AttendanceSettingsDefaultScheduleItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceSettingsDefaultScheduleItem {
    /**
     * Entrada, HH:MM.
     */
    @JsonProperty("start")
    private String start;

    /**
     * Salida, HH:MM.
     */
    @JsonProperty("end")
    private String end;

    /**
     * Minutos de comida.
     */
    @JsonProperty("break_minutes")
    private Long breakMinutes;

    /**
     * Los tramos de un turno partido; vacío si es uno.
     */
    @JsonProperty("segments")
    private List<AttendanceSettingsDefaultScheduleItemSegment> segments;

    /**
     * true si el descanso cuenta como jornada.
     */
    @JsonProperty("break_paid")
    private Boolean breakPaid;

    /**
     * Entrada, HH:MM.
     */
    public String getStart() {
        return start;
    }

    public AttendanceSettingsDefaultScheduleItem setStart(String start) {
        this.start = start;
        return this;
    }

    /**
     * Salida, HH:MM.
     */
    public String getEnd() {
        return end;
    }

    public AttendanceSettingsDefaultScheduleItem setEnd(String end) {
        this.end = end;
        return this;
    }

    /**
     * Minutos de comida.
     */
    public Long getBreakMinutes() {
        return breakMinutes;
    }

    public AttendanceSettingsDefaultScheduleItem setBreakMinutes(Long breakMinutes) {
        this.breakMinutes = breakMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSettingsDefaultScheduleItem setBreakMinutes(long breakMinutes) {
        return setBreakMinutes(Long.valueOf(breakMinutes));
    }

    /**
     * Los tramos de un turno partido; vacío si es uno.
     */
    public List<AttendanceSettingsDefaultScheduleItemSegment> getSegments() {
        return segments;
    }

    public AttendanceSettingsDefaultScheduleItem setSegments(List<AttendanceSettingsDefaultScheduleItemSegment> segments) {
        this.segments = segments;
        return this;
    }

    /**
     * true si el descanso cuenta como jornada.
     */
    public Boolean getBreakPaid() {
        return breakPaid;
    }

    public AttendanceSettingsDefaultScheduleItem setBreakPaid(Boolean breakPaid) {
        this.breakPaid = breakPaid;
        return this;
    }
}
