// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * ClosedPeriodChangesAccountNow: Ahora.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClosedPeriodChangesAccountNow {
    /**
     * Cargos.
     */
    @JsonProperty("debit")
    private BigDecimal debit;

    /**
     * Abonos.
     */
    @JsonProperty("credit")
    private BigDecimal credit;

    /**
     * Saldo final.
     */
    @JsonProperty("balance")
    private BigDecimal balance;

    /**
     * Cargos.
     */
    public BigDecimal getDebit() {
        return debit;
    }

    public ClosedPeriodChangesAccountNow setDebit(BigDecimal debit) {
        this.debit = debit;
        return this;
    }

    @JsonIgnore
    public ClosedPeriodChangesAccountNow setDebit(double debit) {
        return setDebit(BigDecimal.valueOf(debit));
    }

    /**
     * Abonos.
     */
    public BigDecimal getCredit() {
        return credit;
    }

    public ClosedPeriodChangesAccountNow setCredit(BigDecimal credit) {
        this.credit = credit;
        return this;
    }

    @JsonIgnore
    public ClosedPeriodChangesAccountNow setCredit(double credit) {
        return setCredit(BigDecimal.valueOf(credit));
    }

    /**
     * Saldo final.
     */
    public BigDecimal getBalance() {
        return balance;
    }

    public ClosedPeriodChangesAccountNow setBalance(BigDecimal balance) {
        this.balance = balance;
        return this;
    }

    @JsonIgnore
    public ClosedPeriodChangesAccountNow setBalance(double balance) {
        return setBalance(BigDecimal.valueOf(balance));
    }
}
