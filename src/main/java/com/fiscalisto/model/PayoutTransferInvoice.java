// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PayoutTransferInvoice: PayoutTransferInvoice.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PayoutTransferInvoice {
    /**
     * Folio fiscal que asigna el SAT (UUID del Timbre Fiscal Digital), en mayúsculas.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * Lo que se paga de la factura, en su moneda (currency).
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Lo mismo en pesos: lo que sale por SPEI. Igual a amount en una factura en pesos.
     */
    @JsonProperty("amount_mxn")
    private BigDecimal amountMxn;

    /**
     * En otra moneda, los pesos por 1 con que se convirtió (hasta 6 decimales); null en pesos.
     */
    @JsonProperty("exchange_rate")
    private BigDecimal exchangeRate;

    /**
     * De dónde salió exchange_rate: official (el oficial del día: DOF o Banxico), invoice (el de la factura), agreed (acordado con el proveedor: agreed_exchange_rates) o manual. null en pesos.
     * <p>
     * Valores: official, invoice, agreed, manual.
     */
    @JsonProperty("exchange_rate_source")
    private String exchangeRateSource;

    /**
     * true si es un pago sin factura (anticipo, depósito…).
     */
    @JsonProperty("without_invoice")
    private Boolean withoutInvoice;

    /**
     * Descripción.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Folio fiscal que asigna el SAT (UUID del Timbre Fiscal Digital), en mayúsculas.
     */
    public String getUuid() {
        return uuid;
    }

    public PayoutTransferInvoice setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * Lo que se paga de la factura, en su moneda (currency).
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PayoutTransferInvoice setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PayoutTransferInvoice setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    public String getCurrency() {
        return currency;
    }

    public PayoutTransferInvoice setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Lo mismo en pesos: lo que sale por SPEI. Igual a amount en una factura en pesos.
     */
    public BigDecimal getAmountMxn() {
        return amountMxn;
    }

    public PayoutTransferInvoice setAmountMxn(BigDecimal amountMxn) {
        this.amountMxn = amountMxn;
        return this;
    }

    @JsonIgnore
    public PayoutTransferInvoice setAmountMxn(double amountMxn) {
        return setAmountMxn(BigDecimal.valueOf(amountMxn));
    }

    /**
     * En otra moneda, los pesos por 1 con que se convirtió (hasta 6 decimales); null en pesos.
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public PayoutTransferInvoice setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
        return this;
    }

    @JsonIgnore
    public PayoutTransferInvoice setExchangeRate(double exchangeRate) {
        return setExchangeRate(BigDecimal.valueOf(exchangeRate));
    }

    /**
     * De dónde salió exchange_rate: official (el oficial del día: DOF o Banxico), invoice (el de la factura), agreed (acordado con el proveedor: agreed_exchange_rates) o manual. null en pesos.
     * <p>
     * Valores: official, invoice, agreed, manual.
     */
    public String getExchangeRateSource() {
        return exchangeRateSource;
    }

    public PayoutTransferInvoice setExchangeRateSource(String exchangeRateSource) {
        this.exchangeRateSource = exchangeRateSource;
        return this;
    }

    /**
     * true si es un pago sin factura (anticipo, depósito…).
     */
    public Boolean getWithoutInvoice() {
        return withoutInvoice;
    }

    public PayoutTransferInvoice setWithoutInvoice(Boolean withoutInvoice) {
        this.withoutInvoice = withoutInvoice;
        return this;
    }

    /**
     * Descripción.
     */
    public String getDescription() {
        return description;
    }

    public PayoutTransferInvoice setDescription(String description) {
        this.description = description;
        return this;
    }
}
