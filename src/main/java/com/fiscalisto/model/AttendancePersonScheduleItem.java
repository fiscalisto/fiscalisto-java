// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * AttendancePersonScheduleItem: AttendancePersonScheduleItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendancePersonScheduleItem {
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
    private List<AttendancePersonScheduleItemSegment> segments;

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

    public AttendancePersonScheduleItem setStart(String start) {
        this.start = start;
        return this;
    }

    /**
     * Salida, HH:MM.
     */
    public String getEnd() {
        return end;
    }

    public AttendancePersonScheduleItem setEnd(String end) {
        this.end = end;
        return this;
    }

    /**
     * Minutos de comida.
     */
    public Long getBreakMinutes() {
        return breakMinutes;
    }

    public AttendancePersonScheduleItem setBreakMinutes(Long breakMinutes) {
        this.breakMinutes = breakMinutes;
        return this;
    }

    @JsonIgnore
    public AttendancePersonScheduleItem setBreakMinutes(long breakMinutes) {
        return setBreakMinutes(Long.valueOf(breakMinutes));
    }

    /**
     * Los tramos de un turno partido; vacío si es uno.
     */
    public List<AttendancePersonScheduleItemSegment> getSegments() {
        return segments;
    }

    public AttendancePersonScheduleItem setSegments(List<AttendancePersonScheduleItemSegment> segments) {
        this.segments = segments;
        return this;
    }

    /**
     * true si el descanso cuenta como jornada.
     */
    public Boolean getBreakPaid() {
        return breakPaid;
    }

    public AttendancePersonScheduleItem setBreakPaid(Boolean breakPaid) {
        this.breakPaid = breakPaid;
        return this;
    }
}
