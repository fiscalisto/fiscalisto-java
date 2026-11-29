// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * AnnualReturnInterestLimit: AnnualReturnInterestLimit.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnnualReturnInterestLimit {
    /**
     * La parte de la utilidad fiscal ajustada que pueden llegar a ser los intereses netos: 0.3, o 0.2 desde 2027.
     */
    @JsonProperty("rate")
    private BigDecimal rate;

    /**
     * Los intereses a cargo de sus libros (cuentas 701.04 a 701.09).
     */
    @JsonProperty("interest_expense")
    private BigDecimal interestExpense;

    /**
     * Los intereses a favor de sus libros (cuentas 702.04 a 702.09).
     */
    @JsonProperty("interest_income")
    private BigDecimal interestIncome;

    /**
     * La utilidad fiscal ajustada: la utilidad fiscal (menos la pérdida) más los intereses a cargo y la deducción de inversiones.
     */
    @JsonProperty("adjusted_tax_profit")
    private BigDecimal adjustedTaxProfit;

    /**
     * Los intereses a cargo menos los a favor y los $20 millones.
     */
    @JsonProperty("net_interest")
    private BigDecimal netInterest;

    /**
     * Los intereses netos que sí se deducen.
     */
    @JsonProperty("limit")
    private BigDecimal limit;

    /**
     * Lo que no sería deducible: estimado, para capturarlo como partida (el grupo comparte los $20 millones).
     */
    @JsonProperty("not_deductible")
    private BigDecimal notDeductible;

    /**
     * La parte de la utilidad fiscal ajustada que pueden llegar a ser los intereses netos: 0.3, o 0.2 desde 2027.
     */
    public BigDecimal getRate() {
        return rate;
    }

    public AnnualReturnInterestLimit setRate(BigDecimal rate) {
        this.rate = rate;
        return this;
    }

    @JsonIgnore
    public AnnualReturnInterestLimit setRate(double rate) {
        return setRate(BigDecimal.valueOf(rate));
    }

    /**
     * Los intereses a cargo de sus libros (cuentas 701.04 a 701.09).
     */
    public BigDecimal getInterestExpense() {
        return interestExpense;
    }

    public AnnualReturnInterestLimit setInterestExpense(BigDecimal interestExpense) {
        this.interestExpense = interestExpense;
        return this;
    }

    @JsonIgnore
    public AnnualReturnInterestLimit setInterestExpense(double interestExpense) {
        return setInterestExpense(BigDecimal.valueOf(interestExpense));
    }

    /**
     * Los intereses a favor de sus libros (cuentas 702.04 a 702.09).
     */
    public BigDecimal getInterestIncome() {
        return interestIncome;
    }

    public AnnualReturnInterestLimit setInterestIncome(BigDecimal interestIncome) {
        this.interestIncome = interestIncome;
        return this;
    }

    @JsonIgnore
    public AnnualReturnInterestLimit setInterestIncome(double interestIncome) {
        return setInterestIncome(BigDecimal.valueOf(interestIncome));
    }

    /**
     * La utilidad fiscal ajustada: la utilidad fiscal (menos la pérdida) más los intereses a cargo y la deducción de inversiones.
     */
    public BigDecimal getAdjustedTaxProfit() {
        return adjustedTaxProfit;
    }

    public AnnualReturnInterestLimit setAdjustedTaxProfit(BigDecimal adjustedTaxProfit) {
        this.adjustedTaxProfit = adjustedTaxProfit;
        return this;
    }

    @JsonIgnore
    public AnnualReturnInterestLimit setAdjustedTaxProfit(double adjustedTaxProfit) {
        return setAdjustedTaxProfit(BigDecimal.valueOf(adjustedTaxProfit));
    }

    /**
     * Los intereses a cargo menos los a favor y los $20 millones.
     */
    public BigDecimal getNetInterest() {
        return netInterest;
    }

    public AnnualReturnInterestLimit setNetInterest(BigDecimal netInterest) {
        this.netInterest = netInterest;
        return this;
    }

    @JsonIgnore
    public AnnualReturnInterestLimit setNetInterest(double netInterest) {
        return setNetInterest(BigDecimal.valueOf(netInterest));
    }

    /**
     * Los intereses netos que sí se deducen.
     */
    public BigDecimal getLimit() {
        return limit;
    }

    public AnnualReturnInterestLimit setLimit(BigDecimal limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public AnnualReturnInterestLimit setLimit(double limit) {
        return setLimit(BigDecimal.valueOf(limit));
    }

    /**
     * Lo que no sería deducible: estimado, para capturarlo como partida (el grupo comparte los $20 millones).
     */
    public BigDecimal getNotDeductible() {
        return notDeductible;
    }

    public AnnualReturnInterestLimit setNotDeductible(BigDecimal notDeductible) {
        this.notDeductible = notDeductible;
        return this;
    }

    @JsonIgnore
    public AnnualReturnInterestLimit setNotDeductible(double notDeductible) {
        return setNotDeductible(BigDecimal.valueOf(notDeductible));
    }
}
