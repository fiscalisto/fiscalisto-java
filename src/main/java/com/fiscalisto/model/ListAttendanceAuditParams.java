// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListAttendanceAuditParams: los campos de «Listar el historial de cambios».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListAttendanceAuditParams {
    /**
     * Cuántos por página, de 1 a 100. Por omisión 10.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    @JsonProperty("starting_after")
    private String startingAfter;

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Solo los de este empleado (emp_…).
     */
    @JsonProperty("employee")
    private String employee;

    /**
     * Solo un tipo: marks (marcas), days (notas de día), overtime (horas extra), requests (correcciones pedidas), weeks (semanas confirmadas), rules (reglas, lugares, personas y turnos) o kiosks (checadores).
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * Hechos desde este día, AAAA-MM-DD (hora de la Ciudad de México).
     */
    @JsonProperty("from")
    private String from;

    /**
     * Hechos hasta este día, AAAA-MM-DD.
     */
    @JsonProperty("to")
    private String to;

    /**
     * Que tocan días desde este, AAAA-MM-DD (el día de la marca o la nota).
     */
    @JsonProperty("day_from")
    private String dayFrom;

    /**
     * Que tocan días hasta este, AAAA-MM-DD.
     */
    @JsonProperty("day_to")
    private String dayTo;

    /**
     * Cuántos por página, de 1 a 100. Por omisión 10.
     */
    public Long getLimit() {
        return limit;
    }

    public ListAttendanceAuditParams setLimit(Long limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public ListAttendanceAuditParams setLimit(long limit) {
        return setLimit(Long.valueOf(limit));
    }

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    public String getStartingAfter() {
        return startingAfter;
    }

    public ListAttendanceAuditParams setStartingAfter(String startingAfter) {
        this.startingAfter = startingAfter;
        return this;
    }

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListAttendanceAuditParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Solo los de este empleado (emp_…).
     */
    public String getEmployee() {
        return employee;
    }

    public ListAttendanceAuditParams setEmployee(String employee) {
        this.employee = employee;
        return this;
    }

    /**
     * Solo un tipo: marks (marcas), days (notas de día), overtime (horas extra), requests (correcciones pedidas), weeks (semanas confirmadas), rules (reglas, lugares, personas y turnos) o kiosks (checadores).
     */
    public String getKind() {
        return kind;
    }

    public ListAttendanceAuditParams setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * Hechos desde este día, AAAA-MM-DD (hora de la Ciudad de México).
     */
    public String getFrom() {
        return from;
    }

    public ListAttendanceAuditParams setFrom(String from) {
        this.from = from;
        return this;
    }

    /**
     * Hechos hasta este día, AAAA-MM-DD.
     */
    public String getTo() {
        return to;
    }

    public ListAttendanceAuditParams setTo(String to) {
        this.to = to;
        return this;
    }

    /**
     * Que tocan días desde este, AAAA-MM-DD (el día de la marca o la nota).
     */
    public String getDayFrom() {
        return dayFrom;
    }

    public ListAttendanceAuditParams setDayFrom(String dayFrom) {
        this.dayFrom = dayFrom;
        return this;
    }

    /**
     * Que tocan días hasta este, AAAA-MM-DD.
     */
    public String getDayTo() {
        return dayTo;
    }

    public ListAttendanceAuditParams setDayTo(String dayTo) {
        this.dayTo = dayTo;
        return this;
    }
}
