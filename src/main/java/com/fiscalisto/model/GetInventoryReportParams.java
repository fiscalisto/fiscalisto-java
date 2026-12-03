// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * GetInventoryReportParams: los campos de «Ver un reporte de inventario».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetInventoryReportParams {
    /**
     * valuation, rotation, slow_moving, expiring o abc.
     * <p>
     * Valores: valuation, rotation, slow_moving, expiring, abc.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("type")
    private String type;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Solo este almacén (whs_…). Por omisión, todos.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * valuation: el día (AAAA-MM-DD). Por omisión, hoy.
     */
    @JsonProperty("date")
    private String date;

    /**
     * El periodo, de 7 a 730 días (no en valuation). Por omisión 90; 60 en expiring y 365 en abc.
     */
    @JsonProperty("days")
    private Long days;

    /**
     * valuation, rotation, slow_moving, expiring o abc.
     * <p>
     * Valores: valuation, rotation, slow_moving, expiring, abc.
     * <p>
     * Obligatorio.
     */
    public String getType() {
        return type;
    }

    public GetInventoryReportParams setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public GetInventoryReportParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Solo este almacén (whs_…). Por omisión, todos.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public GetInventoryReportParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * valuation: el día (AAAA-MM-DD). Por omisión, hoy.
     */
    public String getDate() {
        return date;
    }

    public GetInventoryReportParams setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * El periodo, de 7 a 730 días (no en valuation). Por omisión 90; 60 en expiring y 365 en abc.
     */
    public Long getDays() {
        return days;
    }

    public GetInventoryReportParams setDays(Long days) {
        this.days = days;
        return this;
    }

    @JsonIgnore
    public GetInventoryReportParams setDays(long days) {
        return setDays(Long.valueOf(days));
    }
}
