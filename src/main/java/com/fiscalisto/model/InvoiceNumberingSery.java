// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * InvoiceNumberingSery: InvoiceNumberingSery.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceNumberingSery {
    /**
     * La serie ("" es sin serie).
     */
    @JsonProperty("series")
    private String series;

    /**
     * El tipo de CFDI para el que es; null: cualquiera.
     * <p>
     * Valores: income, credit_note, payment, payroll.
     */
    @JsonProperty("type")
    private String type;

    /**
     * El folio que tomará el siguiente CFDI de la serie.
     */
    @JsonProperty("next_folio")
    private Long nextFolio;

    /**
     * El folio más alto ya emitido en la serie, o null.
     */
    @JsonProperty("highest_issued")
    private Long highestIssued;

    /**
     * La serie ("" es sin serie).
     */
    public String getSeries() {
        return series;
    }

    public InvoiceNumberingSery setSeries(String series) {
        this.series = series;
        return this;
    }

    /**
     * El tipo de CFDI para el que es; null: cualquiera.
     * <p>
     * Valores: income, credit_note, payment, payroll.
     */
    public String getType() {
        return type;
    }

    public InvoiceNumberingSery setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * El folio que tomará el siguiente CFDI de la serie.
     */
    public Long getNextFolio() {
        return nextFolio;
    }

    public InvoiceNumberingSery setNextFolio(Long nextFolio) {
        this.nextFolio = nextFolio;
        return this;
    }

    @JsonIgnore
    public InvoiceNumberingSery setNextFolio(long nextFolio) {
        return setNextFolio(Long.valueOf(nextFolio));
    }

    /**
     * El folio más alto ya emitido en la serie, o null.
     */
    public Long getHighestIssued() {
        return highestIssued;
    }

    public InvoiceNumberingSery setHighestIssued(Long highestIssued) {
        this.highestIssued = highestIssued;
        return this;
    }

    @JsonIgnore
    public InvoiceNumberingSery setHighestIssued(long highestIssued) {
        return setHighestIssued(Long.valueOf(highestIssued));
    }
}
