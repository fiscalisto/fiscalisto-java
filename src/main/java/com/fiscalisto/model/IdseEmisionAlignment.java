// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * IdseEmisionAlignment: Resultado de alinear el registro patronal de los empleados con el que lista la emisión del IMSS.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionAlignment {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * La emisión usada (ide_…).
     */
    @JsonProperty("id")
    private String id;

    /**
     * Emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Periodo de la emisión (AAAA-MM).
     */
    @JsonProperty("period")
    private String period;

    /**
     * Empleados a los que se les cambió el registro patronal.
     */
    @JsonProperty("updated")
    private Long updated;

    /**
     * Registros patronales que aparecen en la emisión.
     */
    @JsonProperty("employer_registrations")
    private List<String> employerRegistrations;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IdseEmisionAlignment setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * La emisión usada (ide_…).
     */
    public String getId() {
        return id;
    }

    public IdseEmisionAlignment setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public IdseEmisionAlignment setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseEmisionAlignment setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public IdseEmisionAlignment setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Periodo de la emisión (AAAA-MM).
     */
    public String getPeriod() {
        return period;
    }

    public IdseEmisionAlignment setPeriod(String period) {
        this.period = period;
        return this;
    }

    /**
     * Empleados a los que se les cambió el registro patronal.
     */
    public Long getUpdated() {
        return updated;
    }

    public IdseEmisionAlignment setUpdated(Long updated) {
        this.updated = updated;
        return this;
    }

    @JsonIgnore
    public IdseEmisionAlignment setUpdated(long updated) {
        return setUpdated(Long.valueOf(updated));
    }

    /**
     * Registros patronales que aparecen en la emisión.
     */
    public List<String> getEmployerRegistrations() {
        return employerRegistrations;
    }

    public IdseEmisionAlignment setEmployerRegistrations(List<String> employerRegistrations) {
        this.employerRegistrations = employerRegistrations;
        return this;
    }
}
