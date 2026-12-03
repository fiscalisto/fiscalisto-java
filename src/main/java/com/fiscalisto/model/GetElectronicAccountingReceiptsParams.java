// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * GetElectronicAccountingReceiptsParams: los campos de «Ver la contabilidad electrónica que recibió el SAT».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetElectronicAccountingReceiptsParams {
    /**
     * El ejercicio (AAAA).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("year")
    private Long year;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El ejercicio (AAAA).
     * <p>
     * Obligatorio.
     */
    public Long getYear() {
        return year;
    }

    public GetElectronicAccountingReceiptsParams setYear(Long year) {
        this.year = year;
        return this;
    }

    @JsonIgnore
    public GetElectronicAccountingReceiptsParams setYear(long year) {
        return setYear(Long.valueOf(year));
    }

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public GetElectronicAccountingReceiptsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }
}
