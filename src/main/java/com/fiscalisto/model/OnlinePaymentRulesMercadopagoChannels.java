// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * OnlinePaymentRulesMercadopagoChannels: Dónde aparece.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlinePaymentRulesMercadopagoChannels {
    /**
     * En el enlace de la factura y su PDF.
     */
    @JsonProperty("invoice")
    private Boolean invoice;

    /**
     * En el portal del cliente.
     */
    @JsonProperty("portal")
    private Boolean portal;

    /**
     * En Punto de venta.
     */
    @JsonProperty("pos")
    private Boolean pos;

    /**
     * En el enlace de la factura y su PDF.
     */
    public Boolean getInvoice() {
        return invoice;
    }

    public OnlinePaymentRulesMercadopagoChannels setInvoice(Boolean invoice) {
        this.invoice = invoice;
        return this;
    }

    /**
     * En el portal del cliente.
     */
    public Boolean getPortal() {
        return portal;
    }

    public OnlinePaymentRulesMercadopagoChannels setPortal(Boolean portal) {
        this.portal = portal;
        return this;
    }

    /**
     * En Punto de venta.
     */
    public Boolean getPos() {
        return pos;
    }

    public OnlinePaymentRulesMercadopagoChannels setPos(Boolean pos) {
        this.pos = pos;
        return this;
    }
}
