// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * OnlinePaymentRulesStripe: Tarjeta con Stripe.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlinePaymentRulesStripe {
    /**
     * Dónde aparece.
     */
    @JsonProperty("channels")
    private OnlinePaymentRulesStripeChannels channels;

    /**
     * Qué monedas.
     * <p>
     * Valores: all, MXN, USD.
     */
    @JsonProperty("currencies")
    private String currencies;

    /**
     * Monto mínimo en pesos, o null.
     */
    @JsonProperty("min_amount")
    private BigDecimal minAmount;

    /**
     * Monto máximo en pesos, o null.
     */
    @JsonProperty("max_amount")
    private BigDecimal maxAmount;

    /**
     * Dónde aparece.
     */
    public OnlinePaymentRulesStripeChannels getChannels() {
        return channels;
    }

    public OnlinePaymentRulesStripe setChannels(OnlinePaymentRulesStripeChannels channels) {
        this.channels = channels;
        return this;
    }

    /**
     * Qué monedas.
     * <p>
     * Valores: all, MXN, USD.
     */
    public String getCurrencies() {
        return currencies;
    }

    public OnlinePaymentRulesStripe setCurrencies(String currencies) {
        this.currencies = currencies;
        return this;
    }

    /**
     * Monto mínimo en pesos, o null.
     */
    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public OnlinePaymentRulesStripe setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
        return this;
    }

    @JsonIgnore
    public OnlinePaymentRulesStripe setMinAmount(double minAmount) {
        return setMinAmount(BigDecimal.valueOf(minAmount));
    }

    /**
     * Monto máximo en pesos, o null.
     */
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public OnlinePaymentRulesStripe setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
        return this;
    }

    @JsonIgnore
    public OnlinePaymentRulesStripe setMaxAmount(double maxAmount) {
        return setMaxAmount(BigDecimal.valueOf(maxAmount));
    }
}
