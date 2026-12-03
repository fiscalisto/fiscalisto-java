// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * AttendanceReportEmployeeDisabilityByType: Esos días por tipo de incapacidad del IMSS (01 a 04); los que no tienen tipo no aparecen.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceReportEmployeeDisabilityByType {
    /**
     * Días de riesgo de trabajo.
     */
    @JsonProperty("01")
    private Long x01;

    /**
     * Días de enfermedad general.
     */
    @JsonProperty("02")
    private Long x02;

    /**
     * Días de maternidad.
     */
    @JsonProperty("03")
    private Long x03;

    /**
     * Días de licencia por cuidados médicos de hijos con cáncer.
     */
    @JsonProperty("04")
    private Long x04;

    /**
     * Días de riesgo de trabajo.
     */
    public Long getX01() {
        return x01;
    }

    public AttendanceReportEmployeeDisabilityByType setX01(Long x01) {
        this.x01 = x01;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDisabilityByType setX01(long x01) {
        return setX01(Long.valueOf(x01));
    }

    /**
     * Días de enfermedad general.
     */
    public Long getX02() {
        return x02;
    }

    public AttendanceReportEmployeeDisabilityByType setX02(Long x02) {
        this.x02 = x02;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDisabilityByType setX02(long x02) {
        return setX02(Long.valueOf(x02));
    }

    /**
     * Días de maternidad.
     */
    public Long getX03() {
        return x03;
    }

    public AttendanceReportEmployeeDisabilityByType setX03(Long x03) {
        this.x03 = x03;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDisabilityByType setX03(long x03) {
        return setX03(Long.valueOf(x03));
    }

    /**
     * Días de licencia por cuidados médicos de hijos con cáncer.
     */
    public Long getX04() {
        return x04;
    }

    public AttendanceReportEmployeeDisabilityByType setX04(Long x04) {
        this.x04 = x04;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDisabilityByType setX04(long x04) {
        return setX04(Long.valueOf(x04));
    }
}
