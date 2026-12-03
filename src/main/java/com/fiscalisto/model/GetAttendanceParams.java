// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * GetAttendanceParams: los campos de «Ver la asistencia de un periodo».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetAttendanceParams {
    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Primer día, AAAA-MM-DD.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("from")
    private String from;

    /**
     * Último día, AAAA-MM-DD (hasta 366 días después de from).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("to")
    private String to;

    /**
     * Solo este empleado (emp_…), con sus días y marcas.
     */
    @JsonProperty("employee")
    private String employee;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public GetAttendanceParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Primer día, AAAA-MM-DD.
     * <p>
     * Obligatorio.
     */
    public String getFrom() {
        return from;
    }

    public GetAttendanceParams setFrom(String from) {
        this.from = from;
        return this;
    }

    /**
     * Último día, AAAA-MM-DD (hasta 366 días después de from).
     * <p>
     * Obligatorio.
     */
    public String getTo() {
        return to;
    }

    public GetAttendanceParams setTo(String to) {
        this.to = to;
        return this;
    }

    /**
     * Solo este empleado (emp_…), con sus días y marcas.
     */
    public String getEmployee() {
        return employee;
    }

    public GetAttendanceParams setEmployee(String employee) {
        this.employee = employee;
        return this;
    }
}
