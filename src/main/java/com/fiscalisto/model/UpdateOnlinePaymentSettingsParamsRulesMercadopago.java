// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateOnlinePaymentSettingsParamsRulesMercadopago: Mercado Pago.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateOnlinePaymentSettingsParamsRulesMercadopago {
    /**
     * Dónde aparece.
     */
    @JsonProperty("channels")
    private UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels channels;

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
     * Permitir pagar en OXXO.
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
    public UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels getChannels() {
        return channels;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setChannels(UpdateOnlinePaymentSettingsParamsRulesMercadopagoChannels channels) {
        this.channels = channels;
        return this;
    }

    /**
     * Monto mínimo en pesos; null: sin mínimo.
     */
    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
        return this;
    }

    @JsonIgnore
    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setMinAmount(double minAmount) {
        return setMinAmount(BigDecimal.valueOf(minAmount));
    }

    /**
     * Monto máximo en pesos; null: sin máximo.
     */
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
        return this;
    }

    @JsonIgnore
    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setMaxAmount(double maxAmount) {
        return setMaxAmount(BigDecimal.valueOf(maxAmount));
    }

    /**
     * Permitir pagar en OXXO.
     */
    public Boolean getAllowCash() {
        return allowCash;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setAllowCash(Boolean allowCash) {
        this.allowCash = allowCash;
        return this;
    }

    /**
     * Si se puede pagar con transferencia.
     */
    public Boolean getAllowTransfer() {
        return allowTransfer;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setAllowTransfer(Boolean allowTransfer) {
        this.allowTransfer = allowTransfer;
        return this;
    }

    /**
     * Hasta cuántos meses; null: los que ofrezca Mercado Pago.
     */
    public Long getMaxInstallments() {
        return maxInstallments;
    }

    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setMaxInstallments(Long maxInstallments) {
        this.maxInstallments = maxInstallments;
        return this;
    }

    @JsonIgnore
    public UpdateOnlinePaymentSettingsParamsRulesMercadopago setMaxInstallments(long maxInstallments) {
        return setMaxInstallments(Long.valueOf(maxInstallments));
    }
}
