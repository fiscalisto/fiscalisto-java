// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * AlignIdseEmisionRegistrationsParams: los campos de «Alinear registros patronales desde la emisión».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlignIdseEmisionRegistrationsParams {
    /**
     * Solo estos empleados (emp_…, hasta 500, del mismo emisor). Sin employees se revisan todos los empleados activos del emisor.
     */
    @JsonProperty("employees")
    private List<String> employees;

    /**
     * Solo estos empleados (emp_…, hasta 500, del mismo emisor). Sin employees se revisan todos los empleados activos del emisor.
     */
    public List<String> getEmployees() {
        return employees;
    }

    public AlignIdseEmisionRegistrationsParams setEmployees(List<String> employees) {
        this.employees = employees;
        return this;
    }
}
