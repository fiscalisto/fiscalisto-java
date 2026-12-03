// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * OnlinePaymentSettingsMercadopago: Mercado Pago.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlinePaymentSettingsMercadopago {
    /**
     * Si tiene su cuenta de Mercado Pago conectada.
     */
    @JsonProperty("connected")
    private Boolean connected;

    /**
     * Si cobra con Mercado Pago.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * Si tiene su cuenta de Mercado Pago conectada.
     */
    public Boolean getConnected() {
        return connected;
    }

    public OnlinePaymentSettingsMercadopago setConnected(Boolean connected) {
        this.connected = connected;
        return this;
    }

    /**
     * Si cobra con Mercado Pago.
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public OnlinePaymentSettingsMercadopago setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
}
