// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * OnlinePaymentSettings: Los cobros en línea del RFC de un emisor (Ajustes › Cobros en línea): sus procesadores y sus reglas.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlinePaymentSettings {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Stripe (tarjeta).
     */
    @JsonProperty("stripe")
    private OnlinePaymentSettingsStripe stripe;

    /**
     * Mercado Pago.
     */
    @JsonProperty("mercadopago")
    private OnlinePaymentSettingsMercadopago mercadopago;

    /**
     * Si timbra solo el complemento de pago de lo cobrado en línea.
     */
    @JsonProperty("auto_payment_complement")
    private Boolean autoPaymentComplement;

    /**
     * Si el PDF trae «Pague en línea» con QR y enlace.
     */
    @JsonProperty("pdf_pay_link")
    private Boolean pdfPayLink;

    /**
     * rules.
     */
    @JsonProperty("rules")
    private OnlinePaymentRules rules;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public OnlinePaymentSettings setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public OnlinePaymentSettings setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public OnlinePaymentSettings setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public OnlinePaymentSettings setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public OnlinePaymentSettings setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Stripe (tarjeta).
     */
    public OnlinePaymentSettingsStripe getStripe() {
        return stripe;
    }

    public OnlinePaymentSettings setStripe(OnlinePaymentSettingsStripe stripe) {
        this.stripe = stripe;
        return this;
    }

    /**
     * Mercado Pago.
     */
    public OnlinePaymentSettingsMercadopago getMercadopago() {
        return mercadopago;
    }

    public OnlinePaymentSettings setMercadopago(OnlinePaymentSettingsMercadopago mercadopago) {
        this.mercadopago = mercadopago;
        return this;
    }

    /**
     * Si timbra solo el complemento de pago de lo cobrado en línea.
     */
    public Boolean getAutoPaymentComplement() {
        return autoPaymentComplement;
    }

    public OnlinePaymentSettings setAutoPaymentComplement(Boolean autoPaymentComplement) {
        this.autoPaymentComplement = autoPaymentComplement;
        return this;
    }

    /**
     * Si el PDF trae «Pague en línea» con QR y enlace.
     */
    public Boolean getPdfPayLink() {
        return pdfPayLink;
    }

    public OnlinePaymentSettings setPdfPayLink(Boolean pdfPayLink) {
        this.pdfPayLink = pdfPayLink;
        return this;
    }

    /**
     * rules.
     */
    public OnlinePaymentRules getRules() {
        return rules;
    }

    public OnlinePaymentSettings setRules(OnlinePaymentRules rules) {
        this.rules = rules;
        return this;
    }
}
