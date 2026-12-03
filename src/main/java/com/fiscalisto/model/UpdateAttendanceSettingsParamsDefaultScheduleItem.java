// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdateAttendanceSettingsParamsDefaultScheduleItem: UpdateAttendanceSettingsParamsDefaultScheduleItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateAttendanceSettingsParamsDefaultScheduleItem {
    /**
     * Entrada, HH:MM.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("start")
    private String start;

    /**
     * Salida, HH:MM. Antes de la entrada: termina al día siguiente.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("end")
    private String end;

    /**
     * Minutos de comida que se descuentan si no se marcan.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("break_minutes")
    private Long breakMinutes;

    /**
     * Los tramos de un turno partido (dos o tres); el tiempo entre ellos no es jornada.
     */
    @JsonProperty("segments")
    private List<UpdateAttendanceSettingsParamsDefaultScheduleItemSegment> segments;

    /**
     * El descanso cuenta como jornada: no puede salir del lugar (LFT art. 64).
     */
    @JsonProperty("break_paid")
    private Boolean breakPaid;

    /**
     * Entrada, HH:MM.
     * <p>
     * Obligatorio.
     */
    public String getStart() {
        return start;
    }

    public UpdateAttendanceSettingsParamsDefaultScheduleItem setStart(String start) {
        this.start = start;
        return this;
    }

    /**
     * Salida, HH:MM. Antes de la entrada: termina al día siguiente.
     * <p>
     * Obligatorio.
     */
    public String getEnd() {
        return end;
    }

    public UpdateAttendanceSettingsParamsDefaultScheduleItem setEnd(String end) {
        this.end = end;
        return this;
    }

    /**
     * Minutos de comida que se descuentan si no se marcan.
     * <p>
     * Obligatorio.
     */
    public Long getBreakMinutes() {
        return breakMinutes;
    }

    public UpdateAttendanceSettingsParamsDefaultScheduleItem setBreakMinutes(Long breakMinutes) {
        this.breakMinutes = breakMinutes;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParamsDefaultScheduleItem setBreakMinutes(long breakMinutes) {
        return setBreakMinutes(Long.valueOf(breakMinutes));
    }

    /**
     * Los tramos de un turno partido (dos o tres); el tiempo entre ellos no es jornada.
     */
    public List<UpdateAttendanceSettingsParamsDefaultScheduleItemSegment> getSegments() {
        return segments;
    }

    public UpdateAttendanceSettingsParamsDefaultScheduleItem setSegments(List<UpdateAttendanceSettingsParamsDefaultScheduleItemSegment> segments) {
        this.segments = segments;
        return this;
    }

    /**
     * El descanso cuenta como jornada: no puede salir del lugar (LFT art. 64).
     */
    public Boolean getBreakPaid() {
        return breakPaid;
    }

    public UpdateAttendanceSettingsParamsDefaultScheduleItem setBreakPaid(Boolean breakPaid) {
        this.breakPaid = breakPaid;
        return this;
    }
}
