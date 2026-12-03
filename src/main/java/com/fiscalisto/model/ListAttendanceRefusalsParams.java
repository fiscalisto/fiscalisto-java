// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListAttendanceRefusalsParams: los campos de «Listar las marcas rechazadas».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListAttendanceRefusalsParams {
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
     * Desde cuándo, AAAA-MM-DD (hora de la Ciudad de México) o ISO 8601. Por omisión hace 30 días.
     */
    @JsonProperty("from")
    private String from;

    /**
     * Solo las de este empleado (emp_…).
     */
    @JsonProperty("employee")
    private String employee;

    /**
     * Cuántos por página, de 1 a 100. Por omisión 10.
     */
    public Long getLimit() {
        return limit;
    }

    public ListAttendanceRefusalsParams setLimit(Long limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public ListAttendanceRefusalsParams setLimit(long limit) {
        return setLimit(Long.valueOf(limit));
    }

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    public String getStartingAfter() {
        return startingAfter;
    }

    public ListAttendanceRefusalsParams setStartingAfter(String startingAfter) {
        this.startingAfter = startingAfter;
        return this;
    }

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListAttendanceRefusalsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Desde cuándo, AAAA-MM-DD (hora de la Ciudad de México) o ISO 8601. Por omisión hace 30 días.
     */
    public String getFrom() {
        return from;
    }

    public ListAttendanceRefusalsParams setFrom(String from) {
        this.from = from;
        return this;
    }

    /**
     * Solo las de este empleado (emp_…).
     */
    public String getEmployee() {
        return employee;
    }

    public ListAttendanceRefusalsParams setEmployee(String employee) {
        this.employee = employee;
        return this;
    }
}
