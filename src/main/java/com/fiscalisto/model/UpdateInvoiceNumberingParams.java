// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateInvoiceNumberingParams: los campos de «Cambiar una serie y su folio».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceNumberingParams {
    /**
     * La serie (letras y números, como la pide el SAT); "" es sin serie.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("series")
    private String series;

    /**
     * El siguiente folio de la serie: mayor que el último emitido en ella. Si la serie es nueva, empieza ahí.
     */
    @JsonProperty("next_folio")
    private Long nextFolio;

    /**
     * El tipo de CFDI para el que es la serie (income, credit_note, payment, payroll); null: cualquiera. Omitido, no cambia.
     * <p>
     * Valores: income, credit_note, payment, payroll.
     */
    @JsonProperty("type")
    private String type;

    /**
     * Hacerla la serie predeterminada de ese tipo de CFDI para el emisor.
     * <p>
     * Valores: income, credit_note, payment, payroll.
     */
    @JsonProperty("default_for")
    private String defaultFor;

    /**
     * La serie (letras y números, como la pide el SAT); "" es sin serie.
     * <p>
     * Obligatorio.
     */
    public String getSeries() {
        return series;
    }

    public UpdateInvoiceNumberingParams setSeries(String series) {
        this.series = series;
        return this;
    }

    /**
     * El siguiente folio de la serie: mayor que el último emitido en ella. Si la serie es nueva, empieza ahí.
     */
    public Long getNextFolio() {
        return nextFolio;
    }

    public UpdateInvoiceNumberingParams setNextFolio(Long nextFolio) {
        this.nextFolio = nextFolio;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceNumberingParams setNextFolio(long nextFolio) {
        return setNextFolio(Long.valueOf(nextFolio));
    }

    /**
     * El tipo de CFDI para el que es la serie (income, credit_note, payment, payroll); null: cualquiera. Omitido, no cambia.
     * <p>
     * Valores: income, credit_note, payment, payroll.
     */
    public String getType() {
        return type;
    }

    public UpdateInvoiceNumberingParams setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Hacerla la serie predeterminada de ese tipo de CFDI para el emisor.
     * <p>
     * Valores: income, credit_note, payment, payroll.
     */
    public String getDefaultFor() {
        return defaultFor;
    }

    public UpdateInvoiceNumberingParams setDefaultFor(String defaultFor) {
        this.defaultFor = defaultFor;
        return this;
    }
}
