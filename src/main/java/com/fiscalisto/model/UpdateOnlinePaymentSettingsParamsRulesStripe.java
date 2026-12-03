// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateOnlinePaymentSettingsParamsRulesStripe: Tarjeta con Stripe.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateOnlinePaymentSettingsParamsRulesStripe {
    /**
     * Dónde aparece.
     */
    @JsonProperty("channels")
    private UpdateOnlinePaymentSettingsParamsRulesStripeChannels channels;

    /**
     * Qué monedas.
     * <p>
     * Valores: all, MXN, USD.
     */
    @JsonProperty("currencies")
    private String currencies;

    /**
     * Monto mínimo en pesos; null: sin mínimo.
     */
    @JsonProperty("min_amount")
    private BigDecimal minAmount;

    /**
     * Monto máximo en pesos; null: sin máximo.
     */
    @JsonProperty("max_amount")
    private BigDecimal maxAmount;

    /**
     * Dónde aparece.
     */
    public UpdateOnlinePaymentSettingsParamsRulesStripeChannels getChannels() {
        return channels;
    }

    public UpdateOnlinePaymentSettingsParamsRulesStripe setChannels(UpdateOnlinePaymentSettingsParamsRulesStripeChannels channels) {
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

    public UpdateOnlinePaymentSettingsParamsRulesStripe setCurrencies(String currencies) {
        this.currencies = currencies;
        return this;
    }

    /**
     * Monto mínimo en pesos; null: sin mínimo.
     */
    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public UpdateOnlinePaymentSettingsParamsRulesStripe setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
        return this;
    }

    @JsonIgnore
    public UpdateOnlinePaymentSettingsParamsRulesStripe setMinAmount(double minAmount) {
        return setMinAmount(BigDecimal.valueOf(minAmount));
    }

    /**
     * Monto máximo en pesos; null: sin máximo.
     */
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public UpdateOnlinePaymentSettingsParamsRulesStripe setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
        return this;
    }

    @JsonIgnore
    public UpdateOnlinePaymentSettingsParamsRulesStripe setMaxAmount(double maxAmount) {
        return setMaxAmount(BigDecimal.valueOf(maxAmount));
    }
}
