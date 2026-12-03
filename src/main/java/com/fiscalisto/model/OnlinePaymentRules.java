// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * OnlinePaymentRules: Dónde, para qué facturas y con qué procesador aparece «Pagar en línea».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlinePaymentRules {
    /**
     * Tarjeta con Stripe.
     */
    @JsonProperty("stripe")
    private OnlinePaymentRulesStripe stripe;

    /**
     * Mercado Pago.
     */
    @JsonProperty("mercadopago")
    private OnlinePaymentRulesMercadopago mercadopago;

    /**
     * De qué método de pago.
     * <p>
     * Valores: all, PPD, PUE.
     */
    @JsonProperty("payment_method")
    private String paymentMethod;

    /**
     * all todas las series; include solo las de series; exclude todas menos esas.
     * <p>
     * Valores: all, include, exclude.
     */
    @JsonProperty("series_mode")
    private String seriesMode;

    /**
     * Las series de series_mode.
     */
    @JsonProperty("series")
    private List<String> series;

    /**
     * always desde que se emite; overdue solo ya vencida.
     * <p>
     * Valores: always, overdue.
     */
    @JsonProperty("timing")
    private String timing;

    /**
     * Con overdue: días vencida como mínimo.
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
     * Si aplican los dos: ambos, o solo el principal.
     * <p>
     * Valores: both, primary_only.
     */
    @JsonProperty("provider_display")
    private String providerDisplay;

    /**
     * Si se pagan varias facturas juntas desde el portal.
     */
    @JsonProperty("portal_multi_invoice")
    private Boolean portalMultiInvoice;

    /**
     * Tarjeta con Stripe.
     */
    public OnlinePaymentRulesStripe getStripe() {
        return stripe;
    }

    public OnlinePaymentRules setStripe(OnlinePaymentRulesStripe stripe) {
        this.stripe = stripe;
        return this;
    }

    /**
     * Mercado Pago.
     */
    public OnlinePaymentRulesMercadopago getMercadopago() {
        return mercadopago;
    }

    public OnlinePaymentRules setMercadopago(OnlinePaymentRulesMercadopago mercadopago) {
        this.mercadopago = mercadopago;
        return this;
    }

    /**
     * De qué método de pago.
     * <p>
     * Valores: all, PPD, PUE.
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public OnlinePaymentRules setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
        return this;
    }

    /**
     * all todas las series; include solo las de series; exclude todas menos esas.
     * <p>
     * Valores: all, include, exclude.
     */
    public String getSeriesMode() {
        return seriesMode;
    }

    public OnlinePaymentRules setSeriesMode(String seriesMode) {
        this.seriesMode = seriesMode;
        return this;
    }

    /**
     * Las series de series_mode.
     */
    public List<String> getSeries() {
        return series;
    }

    public OnlinePaymentRules setSeries(List<String> series) {
        this.series = series;
        return this;
    }

    /**
     * always desde que se emite; overdue solo ya vencida.
     * <p>
     * Valores: always, overdue.
     */
    public String getTiming() {
        return timing;
    }

    public OnlinePaymentRules setTiming(String timing) {
        this.timing = timing;
        return this;
    }

    /**
     * Con overdue: días vencida como mínimo.
     */
    public Long getOverdueMinDays() {
        return overdueMinDays;
    }

    public OnlinePaymentRules setOverdueMinDays(Long overdueMinDays) {
        this.overdueMinDays = overdueMinDays;
        return this;
    }

    @JsonIgnore
    public OnlinePaymentRules setOverdueMinDays(long overdueMinDays) {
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

    public OnlinePaymentRules setPrimaryProvider(String primaryProvider) {
        this.primaryProvider = primaryProvider;
        return this;
    }

    /**
     * Si aplican los dos: ambos, o solo el principal.
     * <p>
     * Valores: both, primary_only.
     */
    public String getProviderDisplay() {
        return providerDisplay;
    }

    public OnlinePaymentRules setProviderDisplay(String providerDisplay) {
        this.providerDisplay = providerDisplay;
        return this;
    }

    /**
     * Si se pagan varias facturas juntas desde el portal.
     */
    public Boolean getPortalMultiInvoice() {
        return portalMultiInvoice;
    }

    public OnlinePaymentRules setPortalMultiInvoice(Boolean portalMultiInvoice) {
        this.portalMultiInvoice = portalMultiInvoice;
        return this;
    }
}
