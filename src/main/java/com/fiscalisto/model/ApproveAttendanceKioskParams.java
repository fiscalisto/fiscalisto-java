// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ApproveAttendanceKioskParams: los campos de «Aprobar un checador».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApproveAttendanceKioskParams {
    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Los seis números que muestra la tableta al abrir el checador del lugar (duran 30 minutos).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("code")
    private String code;

    /**
     * Su nombre: «Tableta de la entrada». Por omisión «Checador N de &lt;lugar&gt;».
     */
    @JsonProperty("name")
    private String name;

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ApproveAttendanceKioskParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Los seis números que muestra la tableta al abrir el checador del lugar (duran 30 minutos).
     * <p>
     * Obligatorio.
     */
    public String getCode() {
        return code;
    }

    public ApproveAttendanceKioskParams setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Su nombre: «Tableta de la entrada». Por omisión «Checador N de &lt;lugar&gt;».
     */
    public String getName() {
        return name;
    }

    public ApproveAttendanceKioskParams setName(String name) {
        this.name = name;
        return this;
    }
}
