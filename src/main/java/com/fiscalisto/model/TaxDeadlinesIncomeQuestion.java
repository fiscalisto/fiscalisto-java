// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * TaxDeadlinesIncomeQuestion: TaxDeadlinesIncomeQuestion.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TaxDeadlinesIncomeQuestion {
    /**
     * El año de los ingresos.
     */
    @JsonProperty("income_year")
    private Long incomeYear;

    /**
     * El ejercicio cuya DIOT y contabilidad electrónica decide.
     */
    @JsonProperty("decides_year")
    private Long decidesYear;

    /**
     * La respuesta, o null si falta (POST /v1/accounting/income_up_to_4m).
     */
    @JsonProperty("up_to_4m")
    private Boolean upTo4m;

    /**
     * Lo que suman sus CFDI emitidos ese año (una pista), o null.
     */
    @JsonProperty("invoiced")
    private BigDecimal invoiced;

    /**
     * El año de los ingresos.
     */
    public Long getIncomeYear() {
        return incomeYear;
    }

    public TaxDeadlinesIncomeQuestion setIncomeYear(Long incomeYear) {
        this.incomeYear = incomeYear;
        return this;
    }

    @JsonIgnore
    public TaxDeadlinesIncomeQuestion setIncomeYear(long incomeYear) {
        return setIncomeYear(Long.valueOf(incomeYear));
    }

    /**
     * El ejercicio cuya DIOT y contabilidad electrónica decide.
     */
    public Long getDecidesYear() {
        return decidesYear;
    }

    public TaxDeadlinesIncomeQuestion setDecidesYear(Long decidesYear) {
        this.decidesYear = decidesYear;
        return this;
    }

    @JsonIgnore
    public TaxDeadlinesIncomeQuestion setDecidesYear(long decidesYear) {
        return setDecidesYear(Long.valueOf(decidesYear));
    }

    /**
     * La respuesta, o null si falta (POST /v1/accounting/income_up_to_4m).
     */
    public Boolean getUpTo4m() {
        return upTo4m;
    }

    public TaxDeadlinesIncomeQuestion setUpTo4m(Boolean upTo4m) {
        this.upTo4m = upTo4m;
        return this;
    }

    /**
     * Lo que suman sus CFDI emitidos ese año (una pista), o null.
     */
    public BigDecimal getInvoiced() {
        return invoiced;
    }

    public TaxDeadlinesIncomeQuestion setInvoiced(BigDecimal invoiced) {
        this.invoiced = invoiced;
        return this;
    }

    @JsonIgnore
    public TaxDeadlinesIncomeQuestion setInvoiced(double invoiced) {
        return setInvoiced(BigDecimal.valueOf(invoiced));
    }
}
