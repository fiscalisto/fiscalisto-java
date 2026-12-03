// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels: Dónde aparece.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels {
    /**
     * El enlace de la factura (y su PDF).
     */
    @JsonProperty("invoice")
    private Boolean invoice;

    /**
     * El portal del cliente.
     */
    @JsonProperty("portal")
    private Boolean portal;

    /**
     * Punto de venta.
     */
    @JsonProperty("pos")
    private Boolean pos;

    /**
     * El enlace de la factura (y su PDF).
     */
    public Boolean getInvoice() {
        return invoice;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels setInvoice(Boolean invoice) {
        this.invoice = invoice;
        return this;
    }

    /**
     * El portal del cliente.
     */
    public Boolean getPortal() {
        return portal;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels setPortal(Boolean portal) {
        this.portal = portal;
        return this;
    }

    /**
     * Punto de venta.
     */
    public Boolean getPos() {
        return pos;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels setPos(Boolean pos) {
        this.pos = pos;
        return this;
    }
}
