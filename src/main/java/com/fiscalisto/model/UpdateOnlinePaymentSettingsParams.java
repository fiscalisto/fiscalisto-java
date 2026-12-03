// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateOnlinePaymentSettingsParams: los campos de «Cambiar las reglas de cobros en línea».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateOnlinePaymentSettingsParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Poner «Pague en línea» (QR, enlace corto y saldo) en el PDF de las facturas de ingreso con saldo.
     */
    @JsonProperty("pdf_pay_link")
    private Boolean pdfPayLink;

    /**
     * Solo lo que mande cambia; lo demás se queda como está.
     */
    @JsonProperty("rules")
    private UpdateOnlinePaymentSettingsParamsRules rules;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateOnlinePaymentSettingsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Poner «Pague en línea» (QR, enlace corto y saldo) en el PDF de las facturas de ingreso con saldo.
     */
    public Boolean getPdfPayLink() {
        return pdfPayLink;
    }

    public UpdateOnlinePaymentSettingsParams setPdfPayLink(Boolean pdfPayLink) {
        this.pdfPayLink = pdfPayLink;
        return this;
    }

    /**
     * Solo lo que mande cambia; lo demás se queda como está.
     */
    public UpdateOnlinePaymentSettingsParamsRules getRules() {
        return rules;
    }

    public UpdateOnlinePaymentSettingsParams setRules(UpdateOnlinePaymentSettingsParamsRules rules) {
        this.rules = rules;
        return this;
    }
}
