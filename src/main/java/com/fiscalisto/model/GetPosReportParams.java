// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * GetPosReportParams: los campos de «Consultar reporte operativo de Punto de venta».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetPosReportParams {
    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Periodo a consultar: `today`, `7d`, `30d` o `month`. Por omisión `today`.
     * <p>
     * Valores: today, 7d, 30d, month.
     */
    @JsonProperty("period")
    private String period;

    /**
     * Limitar el reporte a una sola caja registradora.
     */
    @JsonProperty("register_id")
    private String registerId;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public GetPosReportParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Periodo a consultar: `today`, `7d`, `30d` o `month`. Por omisión `today`.
     * <p>
     * Valores: today, 7d, 30d, month.
     */
    public String getPeriod() {
        return period;
    }

    public GetPosReportParams setPeriod(String period) {
        this.period = period;
        return this;
    }

    /**
     * Limitar el reporte a una sola caja registradora.
     */
    public String getRegisterId() {
        return registerId;
    }

    public GetPosReportParams setRegisterId(String registerId) {
        this.registerId = registerId;
        return this;
    }
}
