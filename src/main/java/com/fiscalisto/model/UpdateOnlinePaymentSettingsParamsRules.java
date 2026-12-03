// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdateOnlinePaymentSettingsParamsRules: Solo lo que mande cambia; lo demás se queda como está.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateOnlinePaymentSettingsParamsRules {
    /**
     * Tarjeta con Stripe.
     */
    @JsonProperty("stripe")
    private UpdateOnlinePaymentSettingsParamsRulesStripe stripe;

    /**
     * Mercado Pago.
     */
    @JsonProperty("mercadopago")
    private UpdateOnlinePaymentSettingsParamsRulesMercadopago mercadopago;

    /**
     * Método de pago (MetodoPago): PUE (una sola exhibición, por omisión) o PPD (en parcialidades o diferido, se cobra con complementos de pago).
     * <p>
     * Valores: all, PPD, PUE.
     */
    @JsonProperty("payment_method")
    private String paymentMethod;

    /**
     * all: todas las series; include: solo las de series; exclude: todas menos esas.
     * <p>
     * Valores: all, include, exclude.
     */
    @JsonProperty("series_mode")
    private String seriesMode;

    /**
     * Las series de series_mode, hasta 50.
     */
    @JsonProperty("series")
    private List<String> series;

    /**
     * always: desde que se emite; overdue: solo ya vencida.
     * <p>
     * Valores: always, overdue.
     */
    @JsonProperty("timing")
    private String timing;

    /**
     * Con timing overdue: cuántos días vencida como mínimo.
     */
    @JsonProperty("overdue_min_days")
    private Long overdueMinDays;

    /**
     * El que se muestra primero.
     * <p>
     * Valores: stripe, mercadopago.
     */
    @JsonProperty("primary_provider")
    private String primaryProvider;

    /**
     * Si aplican los dos: both muestra ambos; primary_only solo el principal (el otro queda de respaldo).
     * <p>
     * Valores: both, primary_only.
     */
    @JsonProperty("provider_display")
    private String providerDisplay;

    /**
     * Pagar varias facturas juntas en un solo cobro desde el portal.
     */
    @JsonProperty("portal_multi_invoice")
    private Boolean portalMultiInvoice;

    /**
     * Tarjeta con Stripe.
     */
    public UpdateOnlinePaymentSettingsParamsRulesStripe getStripe() {
        return stripe;
    }

    public UpdateOnlinePaymentSettingsParamsRules setStripe(UpdateOnlinePaymentSettingsParamsRulesStripe stripe) {
        this.stripe = stripe;
        return this;
    }

    /**
     * Mercado Pago.
     */
    public UpdateOnlinePaymentSettingsParamsRulesMercadopago getMercadopago() {
        return mercadopago;
    }

    public UpdateOnlinePaymentSettingsParamsRules setMercadopago(UpdateOnlinePaymentSettingsParamsRulesMercadopago mercadopago) {
        this.mercadopago = mercadopago;
        return this;
    }

    /**
     * Método de pago (MetodoPago): PUE (una sola exhibición, por omisión) o PPD (en parcialidades o diferido, se cobra con complementos de pago).
     * <p>
     * Valores: all, PPD, PUE.
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public UpdateOnlinePaymentSettingsParamsRules setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
        return this;
    }

    /**
     * all: todas las series; include: solo las de series; exclude: todas menos esas.
     * <p>
     * Valores: all, include, exclude.
     */
    public String getSeriesMode() {
        return seriesMode;
    }

    public UpdateOnlinePaymentSettingsParamsRules setSeriesMode(String seriesMode) {
        this.seriesMode = seriesMode;
        return this;
    }

    /**
     * Las series de series_mode, hasta 50.
     */
    public List<String> getSeries() {
        return series;
    }

    public UpdateOnlinePaymentSettingsParamsRules setSeries(List<String> series) {
        this.series = series;
        return this;
    }

    /**
     * always: desde que se emite; overdue: solo ya vencida.
     * <p>
     * Valores: always, overdue.
     */
    public String getTiming() {
        return timing;
    }

    public UpdateOnlinePaymentSettingsParamsRules setTiming(String timing) {
        this.timing = timing;
        return this;
    }

    /**
     * Con timing overdue: cuántos días vencida como mínimo.
     */
    public Long getOverdueMinDays() {
        return overdueMinDays;
    }

    public UpdateOnlinePaymentSettingsParamsRules setOverdueMinDays(Long overdueMinDays) {
        this.overdueMinDays = overdueMinDays;
        return this;
    }

    @JsonIgnore
    public UpdateOnlinePaymentSettingsParamsRules setOverdueMinDays(long overdueMinDays) {
        return setOverdueMinDays(Long.valueOf(overdueMinDays));
    }

    /**
     * El que se muestra primero.
     * <p>
     * Valores: stripe, mercadopago.
     */
    public String getPrimaryProvider() {
        return primaryProvider;
    }

    public UpdateOnlinePaymentSettingsParamsRules setPrimaryProvider(String primaryProvider) {
        this.primaryProvider = primaryProvider;
        return this;
    }

    /**
     * Si aplican los dos: both muestra ambos; primary_only solo el principal (el otro queda de respaldo).
     * <p>
     * Valores: both, primary_only.
     */
    public String getProviderDisplay() {
        return providerDisplay;
    }

    public UpdateOnlinePaymentSettingsParamsRules setProviderDisplay(String providerDisplay) {
        this.providerDisplay = providerDisplay;
        return this;
    }

    /**
     * Pagar varias facturas juntas en un solo cobro desde el portal.
     */
    public Boolean getPortalMultiInvoice() {
        return portalMultiInvoice;
    }

    public UpdateOnlinePaymentSettingsParamsRules setPortalMultiInvoice(Boolean portalMultiInvoice) {
        this.portalMultiInvoice = portalMultiInvoice;
        return this;
    }
}
