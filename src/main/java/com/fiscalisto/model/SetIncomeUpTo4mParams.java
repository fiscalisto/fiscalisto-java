// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * SetIncomeUpTo4mParams: los campos de «Contestar si los ingresos de un año pasaron de $4 millones».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetIncomeUpTo4mParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El año de los ingresos; decide la DIOT y la contabilidad electrónica del siguiente.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("income_year")
    private Long incomeYear;

    /**
     * true: sus ingresos de ese año no pasaron de $4,000,000 y no presenta DIOT ni contabilidad electrónica del siguiente; false: sí las presenta; null borra la respuesta.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("up_to_4m")
    private Boolean upTo4m;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public SetIncomeUpTo4mParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El año de los ingresos; decide la DIOT y la contabilidad electrónica del siguiente.
     * <p>
     * Obligatorio.
     */
    public Long getIncomeYear() {
        return incomeYear;
    }

    public SetIncomeUpTo4mParams setIncomeYear(Long incomeYear) {
        this.incomeYear = incomeYear;
        return this;
    }

    @JsonIgnore
    public SetIncomeUpTo4mParams setIncomeYear(long incomeYear) {
        return setIncomeYear(Long.valueOf(incomeYear));
    }

    /**
     * true: sus ingresos de ese año no pasaron de $4,000,000 y no presenta DIOT ni contabilidad electrónica del siguiente; false: sí las presenta; null borra la respuesta.
     * <p>
     * Obligatorio.
     */
    public Boolean getUpTo4m() {
        return upTo4m;
    }

    public SetIncomeUpTo4mParams setUpTo4m(Boolean upTo4m) {
        this.upTo4m = upTo4m;
        return this;
    }
}
