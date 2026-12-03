// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * OnlinePaymentRulesMercadopago: Mercado Pago.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlinePaymentRulesMercadopago {
    /**
     * Dónde aparece.
     */
    @JsonProperty("channels")
    private OnlinePaymentRulesMercadopagoChannels channels;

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
     * Si se puede pagar en OXXO.
     */
    @JsonProperty("allow_cash")
    private Boolean allowCash;

    /**
     * Si se puede pagar con transferencia.
     */
    @JsonProperty("allow_transfer")
    private Boolean allowTransfer;

    /**
     * Hasta cuántos meses; null: los que ofrezca Mercado Pago.
     */
    @JsonProperty("max_installments")
    private Long maxInstallments;

    /**
     * Dónde aparece.
     */
    public OnlinePaymentRulesMercadopagoChannels getChannels() {
        return channels;
    }

    public OnlinePaymentRulesMercadopago setChannels(OnlinePaymentRulesMercadopagoChannels channels) {
        this.channels = channels;
        return this;
    }

    /**
     * Monto mínimo en pesos, o null.
     */
    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public OnlinePaymentRulesMercadopago setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
        return this;
    }

    @JsonIgnore
    public OnlinePaymentRulesMercadopago setMinAmount(double minAmount) {
        return setMinAmount(BigDecimal.valueOf(minAmount));
    }

    /**
     * Monto máximo en pesos, o null.
     */
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public OnlinePaymentRulesMercadopago setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
        return this;
    }

    @JsonIgnore
    public OnlinePaymentRulesMercadopago setMaxAmount(double maxAmount) {
        return setMaxAmount(BigDecimal.valueOf(maxAmount));
    }

    /**
     * Si se puede pagar en OXXO.
     */
    public Boolean getAllowCash() {
        return allowCash;
    }

    public OnlinePaymentRulesMercadopago setAllowCash(Boolean allowCash) {
        this.allowCash = allowCash;
        return this;
    }

    /**
     * Si se puede pagar con transferencia.
     */
    public Boolean getAllowTransfer() {
        return allowTransfer;
    }

    public OnlinePaymentRulesMercadopago setAllowTransfer(Boolean allowTransfer) {
        this.allowTransfer = allowTransfer;
        return this;
    }

    /**
     * Hasta cuántos meses; null: los que ofrezca Mercado Pago.
     */
    public Long getMaxInstallments() {
        return maxInstallments;
    }

    public OnlinePaymentRulesMercadopago setMaxInstallments(Long maxInstallments) {
        this.maxInstallments = maxInstallments;
        return this;
    }

    @JsonIgnore
    public OnlinePaymentRulesMercadopago setMaxInstallments(long maxInstallments) {
        return setMaxInstallments(Long.valueOf(maxInstallments));
    }
}
