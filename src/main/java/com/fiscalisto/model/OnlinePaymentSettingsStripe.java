// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * OnlinePaymentSettingsStripe: Stripe (tarjeta).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlinePaymentSettingsStripe {
    /**
     * Si tiene su cuenta de Stripe conectada.
     */
    @JsonProperty("connected")
    private Boolean connected;

    /**
     * Si cobra con Stripe.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * Si Stripe ya le permite cobrar.
     */
    @JsonProperty("charges_enabled")
    private Boolean chargesEnabled;

    /**
     * Si tiene su cuenta de Stripe conectada.
     */
    public Boolean getConnected() {
        return connected;
    }

    public OnlinePaymentSettingsStripe setConnected(Boolean connected) {
        this.connected = connected;
        return this;
    }

    /**
     * Si cobra con Stripe.
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public OnlinePaymentSettingsStripe setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * Si Stripe ya le permite cobrar.
     */
    public Boolean getChargesEnabled() {
        return chargesEnabled;
    }

    public OnlinePaymentSettingsStripe setChargesEnabled(Boolean chargesEnabled) {
        this.chargesEnabled = chargesEnabled;
        return this;
    }
}
