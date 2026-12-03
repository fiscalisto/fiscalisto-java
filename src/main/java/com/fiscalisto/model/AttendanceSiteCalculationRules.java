// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * AttendanceSiteCalculationRules: Las tolerancias y el redondeo que aplican ahí: los suyos, si no los de la empresa.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceSiteCalculationRules {
    /**
     * Tolerancia de retardo, en minutos.
     */
    @JsonProperty("tolerance_minutes")
    private Long toleranceMinutes;

    /**
     * Tolerancia de horas extra: minutos después de la salida antes de contarlas.
     */
    @JsonProperty("overtime_tolerance_minutes")
    private Long overtimeToleranceMinutes;

    /**
     * Tolerancia de salida anticipada: minutos antes de la salida que no cuentan.
     */
    @JsonProperty("early_leave_tolerance_minutes")
    private Long earlyLeaveToleranceMinutes;

    /**
     * Redondeo de marcas: 0, 5, 10 o 15 minutos.
     */
    @JsonProperty("round_minutes")
    private Long roundMinutes;

    /**
     * Hacia dónde se redondea: nearest (al más cercano), company (a favor de la empresa: entrada hacia arriba, salida hacia abajo) o employee (a favor del empleado).
     * <p>
     * Valores: nearest, company, employee.
     */
    @JsonProperty("round_mode")
    private String roundMode;

    /**
     * Tolerancia de retardo, en minutos.
     */
    public Long getToleranceMinutes() {
        return toleranceMinutes;
    }

    public AttendanceSiteCalculationRules setToleranceMinutes(Long toleranceMinutes) {
        this.toleranceMinutes = toleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSiteCalculationRules setToleranceMinutes(long toleranceMinutes) {
        return setToleranceMinutes(Long.valueOf(toleranceMinutes));
    }

    /**
     * Tolerancia de horas extra: minutos después de la salida antes de contarlas.
     */
    public Long getOvertimeToleranceMinutes() {
        return overtimeToleranceMinutes;
    }

    public AttendanceSiteCalculationRules setOvertimeToleranceMinutes(Long overtimeToleranceMinutes) {
        this.overtimeToleranceMinutes = overtimeToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSiteCalculationRules setOvertimeToleranceMinutes(long overtimeToleranceMinutes) {
        return setOvertimeToleranceMinutes(Long.valueOf(overtimeToleranceMinutes));
    }

    /**
     * Tolerancia de salida anticipada: minutos antes de la salida que no cuentan.
     */
    public Long getEarlyLeaveToleranceMinutes() {
        return earlyLeaveToleranceMinutes;
    }

    public AttendanceSiteCalculationRules setEarlyLeaveToleranceMinutes(Long earlyLeaveToleranceMinutes) {
        this.earlyLeaveToleranceMinutes = earlyLeaveToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSiteCalculationRules setEarlyLeaveToleranceMinutes(long earlyLeaveToleranceMinutes) {
        return setEarlyLeaveToleranceMinutes(Long.valueOf(earlyLeaveToleranceMinutes));
    }

    /**
     * Redondeo de marcas: 0, 5, 10 o 15 minutos.
     */
    public Long getRoundMinutes() {
        return roundMinutes;
    }

    public AttendanceSiteCalculationRules setRoundMinutes(Long roundMinutes) {
        this.roundMinutes = roundMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSiteCalculationRules setRoundMinutes(long roundMinutes) {
        return setRoundMinutes(Long.valueOf(roundMinutes));
    }

    /**
     * Hacia dónde se redondea: nearest (al más cercano), company (a favor de la empresa: entrada hacia arriba, salida hacia abajo) o employee (a favor del empleado).
     * <p>
     * Valores: nearest, company, employee.
     */
    public String getRoundMode() {
        return roundMode;
    }

    public AttendanceSiteCalculationRules setRoundMode(String roundMode) {
        this.roundMode = roundMode;
        return this;
    }
}
